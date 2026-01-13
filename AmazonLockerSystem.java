import java.time.Instant;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class AmazonLockerSystem {
    public static void main(String[] args) throws Exception {

        List<Locker> lockers = List.of(
                new Locker("L1"),
                new Locker("L2")
        );

        LockerService lockerService = new LockerService(lockers);

        PackageItem pkg = new PackageItem(
                "PKG-101",
                "OTP123",
                Instant.now().plusSeconds(5)
        );

        lockerService.assignPackageToAnyLocker(pkg);

        // Simulate multiple customers arriving at same time
        ExecutorService executor = Executors.newFixedThreadPool(3);

        Runnable pickupTask = () ->
                lockerService.pickupPackage("L1", "OTP123");

        executor.submit(pickupTask);
        executor.submit(pickupTask);
        executor.submit(pickupTask);

        executor.shutdown();
        executor.awaitTermination(3, TimeUnit.SECONDS);

        // Let package expire (if not picked)
        Thread.sleep(6000);
        lockerService.runExpiryCheck();
    }
}
