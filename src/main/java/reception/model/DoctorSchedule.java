package reception.model;

import java.util.concurrent.atomic.AtomicInteger;

public class DoctorSchedule {

    AtomicInteger queryId = new AtomicInteger(0);

    public Doctor query(String id) {
        System.out.println("Doctor: " + Thread.currentThread().getName());
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
        if (queryId.incrementAndGet() % 2 == 0) {
            throw new IllegalStateException("Error!");
        }
            return new Doctor("1", "Jan Kowalski", "Kardiolog");
    }
}
