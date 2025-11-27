//package Java_project.Controller;
//
//import Java_project.Pattern.*;
//import Java_project.Model.AppointmentDAO;
//import Java_project.View.AddAppointmentView;
//
//import javax.swing.*;
//import java.sql.Date;
//import java.util.List;
//
//public class AppointmentController {
//    private AddAppointmentView view;
//    private AppointmentDAO dao;
//
//    public AppointmentController(AddAppointmentView view, AppointmentDAO dao) {
//        this.view = view;
//        this.dao = dao;
//
//        loadDoctorsToView();
//        initListeners();
//    }
//
//    // Tải danh sách bác sĩ vào ComboBox
//    private void loadDoctorsToView() {
//        List<String> doctors = dao.getAllDoctorNames();
//        for (String doc : doctors) {
//            view.getCbDoctorName().addItem(doc);
//        }
//    }
//
//    private void initListeners() {
//        // Sự kiện nút Book
//        view.getBtnBook().addActionListener(e -> handleBooking());
//
//        // Sự kiện nút Cancel
//        view.getBtnCancel().addActionListener(e -> clearForm());
//    }
//
//    private void handleBooking() {
//        try {
//            // 1. Lấy dữ liệu từ View
//            String name = view.getPatientName();
//            String phone = view.getPatientPhone();
//            String dobStr = view.getDOB();
//            String ageStr = view.getAge();
//            String symptoms = view.getSymptoms();
//            String doctor = view.getSelectedDoctor();
//            String dateStr = view.getAppointmentDate();
//            String time = view.getSelectedTime();
//
//            // 2. Validate cơ bản
//            if (name.isEmpty() || phone.isEmpty() || dobStr.isEmpty() || dateStr.isEmpty()) {
//                JOptionPane.showMessageDialog(view, "Please fill in all required fields!");
//                return;
//            }
//            if (doctor.isEmpty() || doctor.equals("-- Select Doctor --")) {
//                JOptionPane.showMessageDialog(view, "Please select a doctor!");
//                return;
//            }
//
//            // 3. Chuyển đổi dữ liệu (String -> Date/Int)
//            Date dob = Date.valueOf(dobStr); // Yêu cầu format YYYY-MM-DD
//            Date appointDate = Date.valueOf(dateStr);
//            int age = Integer.parseInt(ageStr);
//
//            // 4. Tạo đối tượng Model
//            Appointment appointment = new Appointment(name, phone, dob, age, symptoms, doctor, appointDate, time);
//
//            // 5. Gọi DAO lưu xuống DB
//            if (dao.addAppointment(appointment)) {
//                JOptionPane.showMessageDialog(view, "Booking Successful!");
//                clearForm();
//            } else {
//                JOptionPane.showMessageDialog(view, "Booking Failed. Please check database connection.");
//            }
//
//        } catch (IllegalArgumentException ex) {
//            JOptionPane.showMessageDialog(view, "Invalid Date Format (Use YYYY-MM-DD) or Age is not a number!");
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage());
//        }
//    }
//
//    private void clearForm() {
//        view.getTxtPatientName().setText("");
//        view.getTxtPatientPhone().setText("");
//        view.getTxtDOB().setText("");
//        view.getTxtAge().setText("");
//        view.getTxtSymptoms().setText("");
//        view.getTxtAppointmentDate().setText("");
//        view.getCbDoctorName().setSelectedIndex(0);
//    }
//}
