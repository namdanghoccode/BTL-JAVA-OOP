package Java_project.Modules;

import Java_project.Controller.*;
import Java_project.Model.PatientDAO;
import Java_project.Model.RoomDAO;
import Java_project.View.*;
import java.util.Map;

public class PatientModule implements IModule<MainAdminController> {
    // Controller điều phối giao diện Admin
    private final MainAdminController mainController;
    // Đối tượng xử lý dữ liệu bệnh nhân
    private final PatientDAO patientDAO;
    // Đối tượng xử lý dữ liệu phòng bệnh
    private final RoomDAO roomDAO;
    // Controller quản lý phòng (để cập nhật giường trống)
    private final RoomController roomController;

    private UpdatePatientView updatePatientView;

    // Các thành phần View và Controller nội bộ
    private PatientView patientView;
    private PatientController patientController;
    private AddPatientView addPatientView;
    private FindForUpdatePatientView findForUpdatePatientView;
    private PatientDischargeView patientDischargeView;

    public PatientModule(MainAdminController mainController, PatientDAO pDAO, RoomDAO rDAO, RoomController rCtrl) {
        this.mainController = mainController;
        this.patientDAO = pDAO;
        this.roomDAO = rDAO;
        this.roomController = rCtrl;
    }

    // Khởi tạo các thành phần quản lý bệnh nhân (nhập viện, xuất viện, cập nhật)
    @Override
    public void initialize() {
        this.patientView = new PatientView();
        this.patientController = new PatientController(patientView, patientDAO);

        this.addPatientView = new AddPatientView();
        new AddPatientController(addPatientView, patientDAO, roomDAO, patientController, roomController);

        this.updatePatientView = new UpdatePatientView();
        new UpdatePatientController(updatePatientView, patientDAO, roomDAO, patientController, roomController);

        this.findForUpdatePatientView = new FindForUpdatePatientView();
        new FindForUpdatePatientController(findForUpdatePatientView, patientDAO, mainController);

        this.patientDischargeView = new PatientDischargeView();
        new PatientDischargeController(patientDischargeView, patientDAO, roomDAO, roomController, patientController);
    }

    // Gán hành động chuyển màn hình cho các nút quản lý bệnh nhân
    @Override
    public void registerActions(Map<String, Runnable> actionMap, MainAdminController mainController) {
        actionMap.put("All Patient Info", () -> {
            patientController.loadData();
            mainController.showPanelInContentArea(patientView);
        });

        actionMap.put("Add Patient", () -> {
            mainController.showPanelInContentArea(addPatientView);
        });

        actionMap.put("Update Patient Info", () -> {
            findForUpdatePatientView.resetForm();
            mainController.showPanelInContentArea(findForUpdatePatientView);
        });

        actionMap.put("Patient Discharge", () -> {
            patientDischargeView.resetForm();
            mainController.showPanelInContentArea(patientDischargeView);
        });
    }

    public UpdatePatientView getUpdateView() { return updatePatientView; }
}