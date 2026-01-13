import java.util.List;

class LockerService {
    private final List<Locker> lockers;

    public LockerService(List<Locker> lockers) {
        this.lockers = lockers;
    }

    public boolean assignPackageToAnyLocker(PackageItem pkg) {
        for (Locker locker : lockers) {
            if (locker.assignPackage(pkg)) {
                System.out.println("Assigned package " + pkg.getPackageId() +
                        " to locker " + locker.getLockerId());
                return true;
            }
        }
        return false;
    }

    public void pickupPackage(String lockerId, String pickupCode) {
        lockers.stream()
                .filter(l -> l.getLockerId().equals(lockerId))
                .findFirst()
                .ifPresent(locker -> {
                    boolean success = locker.pickup(pickupCode);
                    if (!success) {
                        System.out.println(Thread.currentThread().getName() +
                                " failed pickup at locker " + lockerId);
                    }
                });
    }

    public void runExpiryCheck() {
        lockers.forEach(Locker::expireIfNeeded);
    }
}
