package Java_project.Modules;

import Java_project.Controller.ReceptionDoctorController; // [QUAN TRỌNG] Import Controller đúng
import Java_project.Controller.RegisterScheduleController;
import Java_project.Model.EmployeeDAO;
import Java_project.Model.ScheduleDAO;
import Java_project.View.RegisterScheduleView;

import java.util.Map;

// [SỬA] Chỉ định rõ T là ReceptionDoctorController
public class ScheduleModule implements IModule<ReceptionDoctorController> {

    private final ReceptionDoctorController mainController;
    private final ScheduleDAO scheduleDAO;
    private final EmployeeDAO employeeDAO;
    private final String doctorId;

    private RegisterScheduleView registerScheduleView;
    private RegisterScheduleController registerScheduleController;

    public ScheduleModule(ReceptionDoctorController mainController, ScheduleDAO scheduleDAO, String doctorId) {
        this.mainController = mainController;
        this.scheduleDAO = scheduleDAO;
        this.doctorId = doctorId;
        this.employeeDAO = new EmployeeDAO();
    }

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

    /**
     * [SỬA QUAN TRỌNG] Chuyển toàn bộ logic vào hàm override chuẩn này.
     * Lưu ý tham số thứ 2 là ReceptionDoctorController.
     */
    @Override
    public void registerActions(Map<String, Runnable> actionMap, ReceptionDoctorController controller) {

        // --- 1. Nút REGISTER SCHEDULE ---
        actionMap.put("Register Schedule", () -> {
            System.out.println("DEBUG: Đã bấm Register Schedule"); // Thêm log để kiểm tra

            if (registerScheduleController.hasScheduleData()) {
                registerScheduleController.loadDataForViewMode();
                registerScheduleController.setViewTitle("Schedule (Registered)");
            } else {
                registerScheduleController.loadDataForEditMode();
                registerScheduleController.setViewTitle("Register New Schedule");
            }
            // Gọi hàm hiển thị panel
            controller.switchContentPanel(registerScheduleView);
        });

        // --- 2. Nút UPDATE SCHEDULE ---
        actionMap.put("Update Schedule", () -> {
            System.out.println("DEBUG: Đã bấm Update Schedule");

            registerScheduleController.loadDataForEditMode();
            registerScheduleController.setViewTitle("Update Schedule Information");
            controller.switchContentPanel(registerScheduleView);
        });

        // --- 3. Nút SCHEDULE ---
        actionMap.put("Schedule", () -> {
            System.out.println("DEBUG: Đã bấm Schedule");

            registerScheduleController.loadDataForViewMode();
            registerScheduleController.setViewTitle("My Personal Schedule");
            controller.switchContentPanel(registerScheduleView);
        });
    }

    // Xóa hàm registerDoctorActions cũ đi để tránh nhầm lẫn
}