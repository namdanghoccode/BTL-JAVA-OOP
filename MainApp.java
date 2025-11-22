package hospital_management;

import javax.swing.SwingUtilities;
import hospital_management.View.LoginView;
import hospital_management.Model.UserDAO;
import hospital_management.Controller.LoginController;

public class MainApp {
    public static void main(String[] args) {
        // Chạy trên Event Dispatch Thread (EDT) để đảm bảo an toàn cho Swing
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Tạo các thành phần
                LoginView view = new LoginView();
                UserDAO dao = new UserDAO();

                // Liên kết chúng lại bằng Controller
                new LoginController(view, dao);

                // Hiển thị giao diện / Chạy chương trình
                view.setVisible(true);
            }
        });
    }
}