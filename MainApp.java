package Java_project;

import javax.swing.SwingUtilities;
import Java_project.View.LoginView;
import Java_project.Model.UserDAO;
import Java_project.Controller.LoginController;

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