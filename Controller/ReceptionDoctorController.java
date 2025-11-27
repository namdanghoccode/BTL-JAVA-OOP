package Java_project.Controller;

import Java_project.MainApp;
// [SỬA LẠI] Import DoctorUserDAO để dùng session mới
import Java_project.Model.DoctorUserDAO;
import Java_project.Model.EmployeeDAO;
// [ĐÃ XÓA] import Java_project.Model.UserSessionModel; -> Không dùng nữa

import Java_project.Modules.DoctorModule;
import Java_project.View.LogoutView;
import Java_project.View.ReceptionDoctorView;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class ReceptionDoctorController extends ReceptionBaseController {

    private ReceptionDoctorView view;
    private DoctorModule doctorModule;
    private Map<String, Runnable> actionMap;

    public ReceptionDoctorController() {
        this(new ReceptionDoctorView());
    }

    private ReceptionDoctorController(ReceptionDoctorView view) {
        super(view);
        this.view = view;
        this.actionMap = new HashMap<>();

        // 1. Khởi tạo Module
        EmployeeDAO empDao = new EmployeeDAO();
        this.doctorModule = new DoctorModule(this, empDao);
        this.doctorModule.initialize();

        // 2. Đăng ký hành động
        this.doctorModule.registerActions(this.actionMap);

        initController();
        this.view.setVisible(true);
    }

    @Override
    protected void initController() {
        bindButtonAction("Personal Info");
        bindButtonAction("Update Personal Info");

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
                // [SỬA QUAN TRỌNG] Gọi hàm clearSession từ DoctorUserDAO
                DoctorUserDAO.clearSession();

                view.dispose();
                new MainApp().setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }
}