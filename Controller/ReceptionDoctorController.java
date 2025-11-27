package Java_project.Controller;

import Java_project.MainApp;
import Java_project.Model.DoctorUserDAO;
import Java_project.Model.EmployeeDAO;
import Java_project.Model.ScheduleDAO;
import Java_project.Modules.DoctorModule;
import Java_project.Modules.ScheduleModule;
import Java_project.Pattern.Employee;
import Java_project.View.LogoutView;
import Java_project.View.ReceptionDoctorView;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class ReceptionDoctorController extends ReceptionBaseController {

    private ReceptionDoctorView view;
    private DoctorModule doctorModule;
    private ScheduleModule scheduleModule;
    private Map<String, Runnable> actionMap;

    public ReceptionDoctorController() {
        this(new ReceptionDoctorView());
    }

    private ReceptionDoctorController(ReceptionDoctorView view) {
        super(view);
        this.view = view;
        this.actionMap = new HashMap<>();

        // --- 1. KHỞI TẠO CÁC DAO VÀ LẤY THÔNG TIN BÁC SĨ ---
        EmployeeDAO empDao = new EmployeeDAO();
        ScheduleDAO scheduleDAO = new ScheduleDAO();

        String currentDoctorId = "101"; // Giá trị mặc định phòng hờ

        // Lấy username từ Session (phương thức static)
        String username = DoctorUserDAO.getCurrentUsername();

        if (username != null) {
            // Tìm thông tin nhân viên từ username
            Employee emp = empDao.getEmployeeByUsername(username);
            if (emp != null) {
                currentDoctorId = emp.getId(); // Lấy ID thật (VD: "102")
            }
        } else {
            System.err.println("Cảnh báo: Không tìm thấy Session đăng nhập!");
        }

        // --- 2. KHỞI TẠO VÀ ĐĂNG KÝ CÁC MODULE ---

        // Module Doctor (Thông tin cá nhân)
        this.doctorModule = new DoctorModule(this, empDao);
        this.doctorModule.initialize();
        this.doctorModule.registerActions(actionMap, this);

        // Module Schedule (Lịch trình)
        this.scheduleModule = new ScheduleModule(this, scheduleDAO, currentDoctorId);
        this.scheduleModule.initialize();
        this.scheduleModule.registerActions(this.actionMap, this);

        // --- 3. KHỞI CHẠY CONTROLLER ---
        initController();
        this.view.setVisible(true);
    }

    @Override
    protected void initController() {
        // Gắn sự kiện cho các nút Thông tin cá nhân
        bindButtonAction("Personal Info");
        bindButtonAction("Update Personal Info");

        // [QUAN TRỌNG] Gắn sự kiện cho các nút Lịch trình
        // Các tên này phải khớp chính xác với tên nút trong ReceptionDoctorView và trong ScheduleModule
        bindButtonAction("Schedule");
        bindButtonAction("Register Schedule");
        bindButtonAction("Update Schedule");

        // Gắn sự kiện cho nút Appointment (nếu có logic sau này)
        bindButtonAction("Appointment");

        // Gắn sự kiện Logout
        JButton btnLogout = view.getNavigationPanel().getButton("Logout");
        if (btnLogout != null) {
            btnLogout.addActionListener(e -> showLogoutDialog());
        }
    }

    private void bindButtonAction(String buttonName) {
        JButton btn = view.getNavigationPanel().getButton(buttonName);
        if (btn != null && actionMap.containsKey(buttonName)) {
            btn.addActionListener(e -> actionMap.get(buttonName).run());
        }
    }

    public void switchContentPanel(JPanel newPanel) {
        view.getContentPanel().removeAll();
        view.getContentPanel().add(newPanel);
        view.getContentPanel().revalidate();
        view.getContentPanel().repaint();
    }

    public ReceptionDoctorView getView() {
        return view;
    }

    private void showLogoutDialog() {
        LogoutView logoutView = new LogoutView(view.getFrame());
        logoutView.addQuitListener(e -> {
            logoutView.dispose();
            getOnLogoutAction().run();
        });
        logoutView.addBackListener(e -> logoutView.dispose());
        logoutView.setVisible(true);
    }

    @Override
    protected Runnable getOnLogoutAction() {
        return () -> {
            try {
                // Xóa session và quay về màn hình chính
                DoctorUserDAO.clearSession();
                view.dispose();
                new MainApp().setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }
}