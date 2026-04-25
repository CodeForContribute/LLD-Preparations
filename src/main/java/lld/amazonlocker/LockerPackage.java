package lld.amazonlocker;

public class LockerPackage {
    private final String packageId;
    private final String orderId;
    private final PackageSize size;
    private final String recipientEmail;

    public LockerPackage(String packageId, String orderId, PackageSize size, String recipientEmail) {
        this.packageId = packageId;
        this.orderId = orderId;
        this.size = size;
        this.recipientEmail = recipientEmail;
    }

    public String getPackageId() { return packageId; }
    public String getOrderId() { return orderId; }
    public PackageSize getSize() { return size; }
    public String getRecipientEmail() { return recipientEmail; }
}
