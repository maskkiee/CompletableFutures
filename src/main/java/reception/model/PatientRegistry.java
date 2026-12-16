package reception.model;

public class PatientRegistry {

    public Patient query(String id) {
        System.out.println("Patient: " + Thread.currentThread().getName());
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
        return new Patient("1", "Anna Nowak", "123456789");
    }
}
