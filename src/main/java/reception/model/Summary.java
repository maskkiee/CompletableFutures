package reception.model;

public record Summary(Patient patient, Doctor doctor){
    public String toLine() {
        return "name: " + patient.name() + ", phone number " + patient.phoneNumber()
                + " \n Doctor: " + doctor.name() + ", specialization" + doctor.specialization();
    }
}
