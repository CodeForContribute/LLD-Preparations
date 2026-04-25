package lld.amazonlocker;

import java.time.Duration;

/**
 * AMAZON LOCKER SYSTEM - Asked by: Amazon, Walmart
 *
 * APPROACH:
 * 1. LockerLocation has multiple Lockers of different sizes
 * 2. Package assigned to smallest fitting available locker (optimal allocation)
 * 3. OTP generated on storage with TTL; max 3 wrong attempts locks the record
 * 4. Pickup requires packageId + OTP (mirrors real kiosk barcode-then-OTP flow)
 *
 * DESIGN PATTERNS: Strategy (locker selection), Factory (OTP generation)
 */
public class Demo {
    public static void main(String[] args) {
        LockerLocation location = new LockerLocation("LOC-1", "123 Main Street", Duration.ofMinutes(10));
        location.addLocker(new Locker("L1", LockerSize.SMALL));
        location.addLocker(new Locker("L2", LockerSize.SMALL));
        location.addLocker(new Locker("L3", LockerSize.MEDIUM));
        location.addLocker(new Locker("L4", LockerSize.LARGE));
        location.addLocker(new Locker("L5", LockerSize.EXTRA_LARGE));

        System.out.println("Available lockers: " + location.getAvailableCount());

        LockerPackage pkg1 = new LockerPackage("PKG-1", "ORD-101", PackageSize.SMALL, "alice@email.com");
        LockerPackage pkg2 = new LockerPackage("PKG-2", "ORD-102", PackageSize.MEDIUM, "bob@email.com");
        LockerPackage pkg3 = new LockerPackage("PKG-3", "ORD-103", PackageSize.LARGE, "charlie@email.com");

        String otp1 = location.storePackage(pkg1);
        String otp2 = location.storePackage(pkg2);
        String otp3 = location.storePackage(pkg3);

        System.out.println("\nAvailable after storage: " + location.getAvailableCount());

        System.out.println("\n--- Normal pickups ---");
        location.pickupPackage("PKG-1", otp1);
        location.pickupPackage("PKG-2", "000000"); // wrong OTP: 1 failed
        location.pickupPackage("PKG-2", otp2);     // correct OTP still works

        System.out.println("\n--- OTP lockout demo (3 wrong attempts on PKG-3) ---");
        location.pickupPackage("PKG-3", "000000");
        location.pickupPackage("PKG-3", "111111");
        location.pickupPackage("PKG-3", "222222");
        location.pickupPackage("PKG-3", otp3); // correct OTP now rejected — record locked

        System.out.println("\nAvailable after pickups: " + location.getAvailableCount());
    }
}
