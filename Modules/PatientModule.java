package Java_project.Modules;

import Java_project.Controller.*;
import Java_project.Model.PatientDAO;
import Java_project.Model.RoomDAO;
import Java_project.View.*;
import java.util.Map;

// SỬA: Thêm Generic <ReceptionAdminController>
public class PatientModule implements IModule<ReceptionAdminController> {
    private final ReceptionAdminController mainController;
    private final PatientDAO patientDAO;
    private final RoomDAO roomDAO;
    private final RoomController roomController;

    // Public Getter
    private UpdatePatientView updatePatientView;

    // Internal Views
    private PatientView patientView;
    private PatientController patientController;
    private AddPatientView addPatientView;
    private FindForUpdatePatientView findForUpdatePatientView;
    private PatientDischargeView patientDischargeView;

    public PatientModule(ReceptionAdminController mainController, PatientDAO pDAO, RoomDAO rDAO, RoomController rCtrl) {
        this.mainController = mainController;
        this.patientDAO = pDAO;
        this.roomDAO = rDAO;
        this.roomController = rCtrl;
    }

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

    @Override
    public void registerActions(Map<String, Runnable> actionMap, ReceptionAdminController mainController) {
        actionMap.put("All Patient Info", () -> {
            patientController.loadData();
            mainController.showPanelInContentArea(patientView);
        });

        actionMap.put("Add Patient", () -> {
            // addPatientView.resetForm();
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