package Java_project.Modules;

import Java_project.Controller.PatientPersonalInfoController;
import Java_project.Controller.ReceptionPatientController;
import Java_project.Controller.UpdatePersonalInfoController;
import Java_project.Model.PatientUserDAO;
import Java_project.View.PatientPersonalInfoView;
import Java_project.View.UpdatePersonalInfoView;

import java.util.Map;

public class PatientUserModule implements IModule<ReceptionPatientController> {
    private final ReceptionPatientController mainController;
    private final PatientUserDAO patientUserDAO;
    private final String currentUsername;

    // Views & Controllers nội bộ
    private PatientPersonalInfoView patientPersonalInfoView;
    private PatientPersonalInfoController patientPersonalInfoController;

    private UpdatePersonalInfoView updatePersonalInfoView;
    private UpdatePersonalInfoController updatePersonalInfoController;

    public PatientUserModule(ReceptionPatientController mainController, PatientUserDAO dao, String username) {
        this.mainController = mainController;
        this.patientUserDAO = dao;
        this.currentUsername = username;
    }

    @Override
    public void initialize() {
        // 1. Khởi tạo Personal Info
        this.patientPersonalInfoView = new PatientPersonalInfoView();
        this.patientPersonalInfoController = new PatientPersonalInfoController(
                this.patientPersonalInfoView,
                this.patientUserDAO,
                this.currentUsername
        );

        // 2. Khởi tạo Update Personal Info
        this.updatePersonalInfoView = new UpdatePersonalInfoView();
        this.updatePersonalInfoController = new UpdatePersonalInfoController(
                this.updatePersonalInfoView,
                this.patientUserDAO,
                this.currentUsername,
                () -> {
                    // Tải lại dữ liệu mới nhất cho trang Personal Info
                    this.patientPersonalInfoController.loadData();
                }
        );
    }

    @Override
    public void registerActions(Map<String, Runnable> actionMap, ReceptionPatientController mainController) {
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