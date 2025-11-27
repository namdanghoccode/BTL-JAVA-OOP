package Java_project.Controller;

import Java_project.Model.DoctorUserDAO;
// [ĐÃ XÓA] import Java_project.Model.UserSessionModel; -> Không dùng nữa
import Java_project.View.LoginDoctorView;

public class LoginDoctorController extends LoginBaseController {
    private DoctorUserDAO dao;
    private LoginDoctorView view;

    public LoginDoctorController(LoginDoctorView view, DoctorUserDAO dao) {
        super(view);
        this.view = view;
        this.dao = dao;
    }

    @Override
    protected boolean performValidation(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            return false;
        }
        // Gọi hàm kiểm tra đăng nhập (Logic cũ)
        return dao.validateUser(username, password);
    }

    @Override
    protected void onLoginSuccess() {
        // 1. Lấy username
        String username = view.getUsername();

        // 2. [SỬA LẠI] Lưu vào Session (Gọi trực tiếp từ DoctorUserDAO)
        // Thay vì: UserSessionModel.getInstance().setCurrentUser(...)
        DoctorUserDAO.setCurrentUser(username, "Doctor");

        // 3. Chuyển màn hình
        view.dispose();

        // Khởi tạo Controller màn hình chính (trong đó đã có lệnh setVisible(true))
        new ReceptionDoctorController();
    }
}