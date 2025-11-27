//package Java_project.Modules;
//
//import Java_project.Controller.AppointmentController;
//import Java_project.Controller.ReceptionPatientController;
//import Java_project.Model.AppointmentDAO;
//import Java_project.View.AddAppointmentView;
//
//import java.util.Map;
//
//public class AppointmentModule implements IModule<ReceptionPatientController> {
//    private final ReceptionPatientController mainController;
//    private final AppointmentDAO dao;
//
//    private AddAppointmentView appointmentView;
//    private AppointmentController appointmentController;
//
//    public AppointmentModule(ReceptionPatientController mainController, AppointmentDAO dao) {
//        this.mainController = mainController;
//        this.dao = dao;
//    }
//
//    @Override
//    public void initialize() {
//        this.appointmentView = new AddAppointmentView();
//        // Khởi tạo Controller, nó sẽ tự động load bác sĩ và gắn sự kiện
//        this.appointmentController = new AppointmentController(appointmentView, dao);
//    }
//
//    @Override
//    public void registerActions(Map<String, Runnable> actionMap, ReceptionPatientController mainController) {
//        // Khi ấn nút "Appointment" trên menu -> Hiển thị form đặt lịch
//        actionMap.put("Appointment", () -> mainController.showPanelInContentArea(appointmentView));
//    }
//}