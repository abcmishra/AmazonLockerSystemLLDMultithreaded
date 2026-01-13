import java.util.concurrent.locks.ReentrantLock;

class Locker {
    private final String lockerId;
    private final ReentrantLock lock = new ReentrantLock();

    private LockerState state = LockerState.AVAILABLE;
    private PackageItem currentPackage;

    public Locker(String lockerId) {
        this.lockerId = lockerId;
    }

    public String getLockerId() {
        return lockerId;
    }

    // Assign package safely
    public boolean assignPackage(PackageItem pkg) {
        lock.lock();
        try {
            if (state == LockerState.AVAILABLE) {
                this.currentPackage = pkg;
                this.state = LockerState.OCCUPIED;
                return true;
            }
            return false;
        } finally {
            lock.unlock();
        }
    }

    // Pickup package safely
    public boolean pickup(String pickupCode) {
        lock.lock();
        try {
            if (state == LockerState.OCCUPIED &&
                    currentPackage.validatePickupCode(pickupCode) &&
                    !currentPackage.isExpired()) {

                System.out.println(Thread.currentThread().getName() +
                        " picked package " + currentPackage.getPackageId() +
                        " from locker " + lockerId);

                clearLocker();
                return true;
            }
            return false;
        } finally {
            lock.unlock();
        }
    }

    // Expiry cleanup
    public void expireIfNeeded() {
        lock.lock();
        try {
            if (state == LockerState.OCCUPIED && currentPackage.isExpired()) {
                System.out.println("Package expired in locker " + lockerId);
                clearLocker();
            }
        } finally {
            lock.unlock();
        }
    }

    private void clearLocker() {
        this.currentPackage = null;
        this.state = LockerState.AVAILABLE;
    }
}
