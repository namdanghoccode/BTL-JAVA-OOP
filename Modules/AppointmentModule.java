package Java_project.Modules;

import Java_project.Controller.AppointmentController;
import Java_project.Controller.MainPatientController;
import Java_project.Model.AppointmentDAO;
import Java_project.View.AddAppointmentView;

import java.util.Map;

public class AppointmentModule implements IModule<MainPatientController> {
    // Controller điều phối giao diện chính
    private final MainPatientController mainController;
    // Đối tượng xử lý dữ liệu lịch hẹn
    private final AppointmentDAO dao;

    // View và Controller đặt lịch
    private AddAppointmentView appointmentView;
    private AppointmentController appointmentController;

    public AppointmentModule(MainPatientController mainController, AppointmentDAO dao) {
        this.mainController = mainController;
        this.dao = dao;
    }

    // Khởi tạo màn hình và logic đặt lịch
    @Override
    public void initialize() {
        this.appointmentView = new AddAppointmentView();
        this.appointmentController = new AppointmentController(appointmentView, dao);
    }

    // Gán hành động mở màn hình đặt lịch cho nút bấm
    @Override
    public void registerActions(Map<String, Runnable> actionMap, MainPatientController mainController) {
        actionMap.put("Appointment", () -> mainController.showPanelInContentArea(appointmentView));
    }
}