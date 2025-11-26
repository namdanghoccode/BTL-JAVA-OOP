package Java_project.View;

public class ReceptionPatientView extends ReceptionBaseView {

    // Danh sách nút dành riêng cho Patient
    private static final String[] PATIENT_BUTTONS = {
            "Personal Info", "Update Personal Info", "Appointment", "Paying", "Logout"
    };

    public ReceptionPatientView() {
        // Gọi constructor của lớp cha: Tiêu đề "Reception", bộ nút Patient, 4 cột
        super("Reception", PATIENT_BUTTONS, 4);
    }
}