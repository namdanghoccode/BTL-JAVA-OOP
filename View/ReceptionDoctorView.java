package Java_project.View;

public class ReceptionDoctorView extends ReceptionBaseView {
    private static final String[] DOCTOR_BUTTONS = {
            "Personal Info", "Update Personal Info", "Appointment", "Register Schedule", "Update Schedule",
            "Appointment", "Logout"
    };

    public ReceptionDoctorView() {
        super("Doctor Reception", DOCTOR_BUTTONS, 3);
    }
}
