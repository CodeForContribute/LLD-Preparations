package lld.amazonlocker;

public enum LockerSize {
    SMALL, MEDIUM, LARGE, EXTRA_LARGE;

    public boolean canFit(PackageSize packageSize) {
        return this.ordinal() >= packageSize.ordinal();
    }
}
