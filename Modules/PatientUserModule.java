package Java_project.Modules;

import Java_project.Controller.PatientPersonalInfoController;
import Java_project.Controller.MainPatientController;
import Java_project.Controller.UpdatePersonalInfoController;
import Java_project.Model.PatientUserDAO;
import Java_project.View.PatientPersonalInfoView;
import Java_project.View.UpdatePersonalInfoView;

import java.util.Map;

public class PatientUserModule implements IModule<MainPatientController> {

    // Controller điều phối giao diện chính của Bệnh nhân
    private final MainPatientController mainController;
    // Đối tượng xử lý dữ liệu tài khoản bệnh nhân
    private final PatientUserDAO patientUserDAO;
    // Tên tài khoản hiện tại
    private final String currentUsername;

    // Các View và Controller con hiển thị chức năng
    private PatientPersonalInfoView patientPersonalInfoView;
    private PatientPersonalInfoController patientPersonalInfoController;

    private UpdatePersonalInfoView updatePersonalInfoView;
    private UpdatePersonalInfoController updatePersonalInfoController;

    public PatientUserModule(MainPatientController mainController, PatientUserDAO dao, String username) {
        this.mainController = mainController;
        this.patientUserDAO = dao;
        this.currentUsername = username;
    }

    // Khởi tạo các thành phần giao diện và logic xử lý
    @Override
    public void initialize() {
        this.patientPersonalInfoView = new PatientPersonalInfoView();
        this.patientPersonalInfoController = new PatientPersonalInfoController(
                this.patientPersonalInfoView,
                this.patientUserDAO,
                this.currentUsername
        );

        this.updatePersonalInfoView = new UpdatePersonalInfoView();
        this.updatePersonalInfoController = new UpdatePersonalInfoController(
                this.updatePersonalInfoView,
                this.patientUserDAO,
                this.currentUsername,
                () -> {
                    // Tải lại dữ liệu sau khi cập nhật thành công
                    this.patientPersonalInfoController.loadData();
                }
        );
    }

    // Gán hành động cho các nút trên menu Bệnh nhân
    @Override
    public void registerActions(Map<String, Runnable> actionMap, MainPatientController mainController) {
        actionMap.put("Personal Info", () -> {
            patientPersonalInfoController.loadData();
            mainController.showPanelInContentArea(patientPersonalInfoView);
        });

        actionMap.put("Update Personal Info", () -> {
            updatePersonalInfoController.loadData();
            mainController.showPanelInContentArea(updatePersonalInfoView);
        });
    }
}