package lld.amazonlocker;

public class Locker {
    private final String id;
    private final LockerSize size;
    private boolean occupied;
    private LockerPackage currentPackage;

    public Locker(String id, LockerSize size) {
        this.id = id;
        this.size = size;
        this.occupied = false;
    }

    public boolean isAvailable() { return !occupied; }

    public boolean canFit(PackageSize packageSize) {
        return isAvailable() && size.canFit(packageSize);
    }

    /** Atomic claim: returns true if caller successfully stored the package. */
    public synchronized boolean tryStore(LockerPackage pkg) {
        if (!canFit(pkg.getSize())) return false;
        this.currentPackage = pkg;
        this.occupied = true;
        return true;
    }

    public synchronized LockerPackage removePackage() {
        LockerPackage pkg = currentPackage;
        this.currentPackage = null;
        this.occupied = false;
        return pkg;
    }

    public String getId() { return id; }
    public LockerSize getSize() { return size; }
    public LockerPackage getCurrentPackage() { return currentPackage; }
}
