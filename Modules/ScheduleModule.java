package Java_project.Modules;

import Java_project.Controller.MainDoctorController;
import Java_project.Controller.RegisterScheduleController;
import Java_project.Model.EmployeeDAO;
import Java_project.Model.ScheduleDAO;
import Java_project.View.RegisterScheduleView;

import java.util.Map;

public class ScheduleModule implements IModule<MainDoctorController> {

    // Controller điều phối giao diện Bác sĩ
    private final MainDoctorController mainController;
    // Đối tượng xử lý lịch làm việc
    private final ScheduleDAO scheduleDAO;
    // Đối tượng xử lý thông tin nhân viên
    private final EmployeeDAO employeeDAO;
    // Mã định danh bác sĩ hiện tại
    private final String doctorId;

    // View và Controller quản lý lịch làm việc
    private RegisterScheduleView registerScheduleView;
    private RegisterScheduleController registerScheduleController;

    public ScheduleModule(MainDoctorController mainController, ScheduleDAO scheduleDAO, String doctorId) {
        this.mainController = mainController;
        this.scheduleDAO = scheduleDAO;
        this.doctorId = doctorId;
        this.employeeDAO = new EmployeeDAO();
    }

    // Khởi tạo màn hình đăng ký lịch
    @Override
    public void initialize() {
        this.registerScheduleView = new RegisterScheduleView();
        this.registerScheduleController = new RegisterScheduleController(
                registerScheduleView,
                scheduleDAO,
                employeeDAO,
                doctorId
        );
    }

    // Gán hành động cho các nút quản lý lịch làm việc
    @Override
    public void registerActions(Map<String, Runnable> actionMap, MainDoctorController controller) {

        actionMap.put("Register Schedule", () -> {
            // Kiểm tra dữ liệu để hiển thị chế độ Xem hoặc Đăng ký mới
            if (registerScheduleController.hasScheduleData()) {
                registerScheduleController.loadDataForViewMode();
                registerScheduleController.setViewTitle("Schedule (Registered)");
            } else {
                registerScheduleController.loadDataForEditMode();
                registerScheduleController.setViewTitle("Register New Schedule");
            }
            controller.switchContentPanel(registerScheduleView);
        });

        actionMap.put("Update Schedule", () -> {
            // Chuyển sang chế độ Chỉnh sửa lịch
            registerScheduleController.loadDataForEditMode();
            registerScheduleController.setViewTitle("Update Schedule Information");
            controller.switchContentPanel(registerScheduleView);
        });

        actionMap.put("Schedule", () -> {
            // Chuyển sang chế độ Xem lịch
            registerScheduleController.loadDataForViewMode();
            registerScheduleController.setViewTitle("My Personal Schedule");
            controller.switchContentPanel(registerScheduleView);
        });
    }
}