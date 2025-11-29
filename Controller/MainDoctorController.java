package Java_project.Controller;

import Java_project.MainApp;
import Java_project.Model.DoctorUserDAO;
import Java_project.Model.EmployeeDAO;
import Java_project.Objects.Employee;
import Java_project.Model.ScheduleDAO;
import Java_project.Modules.ScheduleModule;
import Java_project.Modules.DoctorModule;
import Java_project.View.LogoutView;
import Java_project.View.ReceptionDoctorView;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class MainDoctorController extends MainBaseController {

    // View chính của màn hình bác sĩ
    private ReceptionDoctorView view;
    // Module quản lý chức năng bác sĩ
    private DoctorModule doctorModule;
    // Module quản lý lịch trình
    private ScheduleModule scheduleModule;
    // Bản đồ ánh xạ tên nút với hành động tương ứng
    private Map<String, Runnable> actionMap;

    public MainDoctorController() {
        this(new ReceptionDoctorView());
    }

    private MainDoctorController(ReceptionDoctorView view) {
        super(view);
        this.view = view;
        this.actionMap = new HashMap<>();

        // Khởi tạo các DAO cần thiết
        EmployeeDAO empDao = new EmployeeDAO();
        ScheduleDAO scheduleDAO = new ScheduleDAO();

        // Lấy ID Bác sĩ hiện tại để truyền vào Module Lịch trình
        String currentDoctorId = "0";
        String username = DoctorUserDAO.getCurrentUsername();
        if (username != null) {
            Employee emp = empDao.getEmployeeByUsername(username);
            if (emp != null) currentDoctorId = emp.getId();
        }

        // Khởi tạo và cấu hình các Module chức năng
        this.doctorModule = new DoctorModule(this, empDao);
        this.doctorModule.initialize();
        this.doctorModule.registerActions(this.actionMap, this);

        this.scheduleModule = new ScheduleModule(this, scheduleDAO, currentDoctorId);
        this.scheduleModule.initialize();
        this.scheduleModule.registerActions(this.actionMap, this);

        initController();
        this.view.setVisible(true);
    }

    // Thiết lập các sự kiện cho menu điều hướng
    @Override
    protected void initController() {
        ReceptionDoctorView docView = (ReceptionDoctorView) this.view;

        bindButtonAction(docView, "Personal Info");
        bindButtonAction(docView, "Update Personal Info");
        bindButtonAction(docView, "Appointment");

        bindButtonAction(docView, "Register Schedule");
        bindButtonAction(docView, "Update Schedule");
        bindButtonAction(docView, "Schedule");

        JButton btnLogout = docView.getNavigationPanel().getButton("Logout");
        if (btnLogout != null) {
            btnLogout.addActionListener(e -> showLogoutDialog());
        }
    }

    // Hàm hỗ trợ gán sự kiện cho nút dựa trên tên
    private void bindButtonAction(ReceptionDoctorView docView, String buttonName) {
        JButton btn = docView.getNavigationPanel().getButton(buttonName);
        if (btn != null && actionMap.containsKey(buttonName)) {
            btn.addActionListener(e -> actionMap.get(buttonName).run());
        }
    }

    // Chuyển đổi panel hiển thị ở khu vực nội dung chính
    public void switchContentPanel(JPanel newPanel) {
        view.getContentPanel().removeAll();
        view.getContentPanel().add(newPanel);
        view.getContentPanel().revalidate();
        view.getContentPanel().repaint();
    }

    public ReceptionDoctorView getView() { return (ReceptionDoctorView)view; }

    // Hiển thị hộp thoại xác nhận đăng xuất
    private void showLogoutDialog() {
        LogoutView logoutView = new LogoutView(view.getFrame());
        logoutView.addQuitListener(e -> { logoutView.dispose(); getOnLogoutAction().run(); });
        logoutView.addBackListener(e -> logoutView.dispose());
        logoutView.setVisible(true);
    }

    // Hành động thực hiện khi xác nhận đăng xuất
    @Override
    protected Runnable getOnLogoutAction() {
        return () -> {
            try {
                DoctorUserDAO.clearSession();
                view.dispose();
                new MainApp().setVisible(true);
            } catch (Exception e) { e.printStackTrace(); }
        };
    }
}