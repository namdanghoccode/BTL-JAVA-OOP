package Java_project.Controller;

import Java_project.View.LoginAdminView; // LoginPatientView cũng là con của class này nên dùng được
import Java_project.MainApp;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.SwingUtilities;

// Abstract Class: Không thể khởi tạo trực tiếp, chỉ dùng để kế thừa
public abstract class LoginBaseController {
    protected LoginAdminView view; // Dùng protected để con có thể truy cập nếu cần

    public LoginBaseController(LoginAdminView view) {
        this.view = view;

        // Gắn sự kiện chung
        this.view.addLoginListener(new LoginListener());

        this.view.addBackListener(e -> {
            view.dispose();
            SwingUtilities.invokeLater(() -> new MainApp().setVisible(true));
        });
    }

    // --- CÁC HÀM TRỪU TƯỢNG (Con bắt buộc phải viết lại) ---

    // 1. Logic kiểm tra tài khoản (Admin check kiểu khác, Patient check kiểu khác)
    protected abstract boolean performValidation(String username, String password);

    // 2. Logic khi đăng nhập thành công (Admin mở Reception, Patient mở trang khác)
    protected abstract void onLoginSuccess();

    // --- LOGIC XỬ LÝ SỰ KIỆN CHUNG ---
    class LoginListener implements ActionListener {
        private boolean isProcessing = false;

        @Override
        public void actionPerformed(ActionEvent e) {
            if (isProcessing) return;
            isProcessing = true;

            String username = view.getUsername();
            String password = view.getUserPassword();

            // Gọi hàm trừu tượng để kiểm tra
            boolean isValid = performValidation(username, password);

            if (isValid) {
                SwingUtilities.invokeLater(() -> {
                    view.showMessage("Đăng nhập thành công!");
                    onLoginSuccess(); // Gọi hàm xử lý thành công
                    view.dispose();
                });
            } else {
                view.showMessage("Sai tên đăng nhập hoặc mật khẩu!");
                isProcessing = false;
            }
        }
    }
}
