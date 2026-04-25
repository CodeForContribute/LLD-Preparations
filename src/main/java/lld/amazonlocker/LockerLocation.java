package lld.amazonlocker;

import java.time.Duration;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class LockerLocation {
    /** Default OTP lifetime — real Amazon lockers typically 3 days. */
    private static final Duration OTP_TTL = Duration.ofDays(3);

    private final String locationId;
    private final String address;
    private final List<Locker> lockers;
    /** keyed by packageId so wrong-OTP attempts target a known record (enables lockout). */
    private final Map<String, OTPRecord> otpByPackage;
    private final Duration otpTtl;

    public LockerLocation(String locationId, String address) {
        this(locationId, address, OTP_TTL);
    }

    public LockerLocation(String locationId, String address, Duration otpTtl) {
        this.locationId = locationId;
        this.address = address;
        this.lockers = new CopyOnWriteArrayList<>();
        this.otpByPackage = new ConcurrentHashMap<>();
        this.otpTtl = otpTtl;
    }

    public void addLocker(Locker locker) { lockers.add(locker); }

    public String storePackage(LockerPackage pkg) {
        // Smallest-fit: iterate by size, claim first that accepts the package atomically.
        Locker selected = lockers.stream()
                .filter(l -> l.canFit(pkg.getSize()))
                .sorted(Comparator.comparingInt(l -> l.getSize().ordinal()))
                .filter(l -> l.tryStore(pkg))
                .findFirst().orElse(null);

        if (selected == null) {
            System.out.println("No available locker for package " + pkg.getPackageId());
            return null;
        }

        String otp = OTPGenerator.generate();
        otpByPackage.put(pkg.getPackageId(), new OTPRecord(otp, selected.getId(), otpTtl));

        System.out.println("Package " + pkg.getPackageId() + " stored in Locker " + selected.getId()
                + " (" + selected.getSize() + "). OTP: " + otp
                + " (valid " + otpTtl.toHours() + "h)");
        return otp;
    }

    /** Kiosk flow: scan email/barcode (packageId) then enter OTP. */
    public LockerPackage pickupPackage(String packageId, String otp) {
        OTPRecord record = otpByPackage.get(packageId);
        if (record == null) {
            System.out.println("No package " + packageId + " at this location");
            return null;
        }
        if (record.isExpired()) {
            System.out.println("OTP expired for " + packageId);
            otpByPackage.remove(packageId);
            return null;
        }
        if (record.isLocked()) {
            System.out.println("OTP locked for " + packageId + " (too many failed attempts)");
            return null;
        }
        if (!record.matches(otp)) {
            System.out.println("Wrong OTP for " + packageId
                    + " (" + record.getFailedAttempts() + "/" + OTPRecord.MAX_ATTEMPTS
                    + (record.isLocked() ? ", LOCKED" : "") + ")");
            return null;
        }

        Locker locker = lockers.stream().filter(l -> l.getId().equals(record.getLockerId()))
                .findFirst().orElse(null);
        if (locker == null) return null;

        LockerPackage pkg = locker.removePackage();
        otpByPackage.remove(packageId);
        System.out.println("Package " + pkg.getPackageId() + " picked up from Locker " + locker.getId());
        return pkg;
    }

    public long getAvailableCount() {
        return lockers.stream().filter(Locker::isAvailable).count();
    }

    public String getLocationId() { return locationId; }
    public String getAddress() { return address; }
}
