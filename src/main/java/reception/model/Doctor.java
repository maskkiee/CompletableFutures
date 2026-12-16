package reception.model;

public record Doctor(String id, String name, String specialization) {

    public static Doctor notRespond(String id) {
        return new Doctor("-", "No Doctor", "-");
    }
}
