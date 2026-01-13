import java.time.Instant;

class PackageItem {
    private final String packageId;
    private final String pickupCode;
    private final Instant expiryTime;

    public PackageItem(String packageId, String pickupCode, Instant expiryTime) {
        this.packageId = packageId;
        this.pickupCode = pickupCode;
        this.expiryTime = expiryTime;
    }

    public String getPackageId() {
        return packageId;
    }

    public boolean isExpired() {
        return Instant.now().isAfter(expiryTime);
    }

    public boolean validatePickupCode(String code) {
        return pickupCode.equals(code);
    }
}
