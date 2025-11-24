package Java_project.View;

public class RegisterPatientView extends LoginAdminView {

    public RegisterPatientView() {
        // 1. Gọi hàm khởi tạo của cha để vẽ giao diện (Text field, label, layout...)
        super();

        // 2. Đổi tiêu đề cửa sổ
        this.setTitle("Patient Registration");

        // 3. Đổi tên nút "Login" thành "Register" (Nhờ hàm ta vừa thêm ở Bước 1)
        this.setLoginButtonText("Register");
    }
}