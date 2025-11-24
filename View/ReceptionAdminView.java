package Java_project.View;

public class ReceptionAdminView extends ReceptionBaseView {

    // Danh sách nút dành riêng cho Admin
    private static final String[] ADMIN_BUTTONS = {
            "All Patient Info", "Add Patient", "Update Patient Info", "Patient Discharge",
            "All Employee Info", "Add Employee", "Update Employee", "Delete Employee",
            "All Room Info", "Add Room", "Update Room", "Delete Room",
            "All Department Info", "Add Department", "Update Department", "Delete Department",
            "Logout"
    };

    public ReceptionAdminView() {
        // Gọi constructor của lớp cha: Tiêu đề "Reception", bộ nút Admin, 4 cột
        super("Reception", ADMIN_BUTTONS, 4);
    }
}