package Java_project.Controller;

import Java_project.Pattern.Appointment;
import Java_project.Pattern.PatientUser; // Import Model PatientUser
import Java_project.Model.AppointmentDAO;
import Java_project.Model.PatientUserDAO; // Import DAO
import Java_project.View.AddAppointmentView;

import javax.swing.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.Date;
import java.util.List;

public class AppointmentController {
    private AddAppointmentView view;
    private AppointmentDAO appointmentDAO;
    private PatientUserDAO patientUserDAO; // Thêm DAO user

    public AppointmentController(AddAppointmentView view, AppointmentDAO appointmentDAO) {
        this.view = view;
        this.appointmentDAO = appointmentDAO;
        this.patientUserDAO = new PatientUserDAO(); // Khởi tạo DAO user

        initListeners();
    }

    private void initListeners() {
        // 1. Sự kiện khi rời khỏi ô nhập ngày
        view.getTxtAppointmentDate().addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                updateDoctorList();
            }
        });

        // 2. Nút Book
        view.getBtnBook().addActionListener(e -> handleBooking());

        // 3. Nút Cancel
        view.getBtnCancel().addActionListener(e -> clearForm());
    }

    private void updateDoctorList() {
        // (Code cũ giữ nguyên - không thay đổi)
        String dateStr = view.getAppointmentDate();
        if (dateStr.isEmpty()) return;

        try {
            java.sql.Date sqlDate = java.sql.Date.valueOf(dateStr);
            List<String> availableDoctors = appointmentDAO.getDoctorsByDate(sqlDate);

            JComboBox<String> cbDoctor = view.getCbDoctorName();
            cbDoctor.removeAllItems();

            if (availableDoctors.isEmpty()) {
                cbDoctor.addItem("Không có bác sĩ làm việc ngày này");
                cbDoctor.setEnabled(false);
            } else {
                for (String docName : availableDoctors) {
                    cbDoctor.addItem(docName);
                }
                cbDoctor.setEnabled(true);
            }
        } catch (IllegalArgumentException e) {
            view.getCbDoctorName().removeAllItems();
            view.getCbDoctorName().addItem("Ngày không hợp lệ (YYYY-MM-DD)");
            view.getCbDoctorName().setEnabled(false);
        }
    }

    private void handleBooking() {
        try {
            // 1. Lấy dữ liệu từ View
            String name = view.getPatientName();
            String phone = view.getPatientPhone();
            String dobStr = view.getDOB();
            String ageStr = view.getAge();
            String symptoms = view.getSymptoms();
            String doctor = view.getSelectedDoctor();
            String dateStr = view.getAppointmentDate();
            String time = view.getSelectedTime();

            // Validate cơ bản
            if (name.isEmpty() || phone.isEmpty() || dobStr.isEmpty() || dateStr.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Vui lòng điền đầy đủ thông tin!");
                return;
            }
            if (doctor.isEmpty() || !view.getCbDoctorName().isEnabled() || doctor.startsWith("Không")) {
                JOptionPane.showMessageDialog(view, "Vui lòng chọn bác sĩ hợp lệ!");
                return;
            }

            // Convert dữ liệu
            java.sql.Date dob = java.sql.Date.valueOf(dobStr);
            java.sql.Date appointDate = java.sql.Date.valueOf(dateStr);
            int age = Integer.parseInt(ageStr);

            // ============================================================
            // BƯỚC QUAN TRỌNG: LẤY ID CỦA NGƯỜI ĐANG ĐĂNG NHẬP
            // ============================================================

            // Giả sử bạn lưu username đăng nhập trong một biến toàn cục hoặc Session
            // Ví dụ: String currentUsername = UserSession.getCurrentUsername();
            // Tạm thời mình lấy ví dụ username là "patient" (bạn hãy thay bằng biến session thực tế của bạn)
            String currentUsername = "patient";

            // Gọi DAO tìm user theo tên để lấy ra ID
            PatientUser currentUser = patientUserDAO.getPatientUserByUsername(currentUsername);

            if (currentUser == null) {
                JOptionPane.showMessageDialog(view, "Lỗi: Không tìm thấy thông tin người dùng đang đăng nhập!");
                return;
            }

            int patientId = currentUser.getId(); // Lấy ID từ database

            // ============================================================

            // 4. Tạo Model Appointment với ID vừa lấy được
            Appointment appointment = new Appointment(
                    patientId, // ID lấy từ database
                    name,
                    phone,
                    dob,
                    age,
                    symptoms,
                    doctor,
                    appointDate,
                    time
            );

            // 5. Lưu vào DB
            if (appointmentDAO.addAppointment(appointment)) {
                JOptionPane.showMessageDialog(view, "Đặt lịch thành công!");
                clearForm();
            } else {
                JOptionPane.showMessageDialog(view, "Đặt lịch thất bại.");
            }

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(view, "Lỗi định dạng ngày hoặc tuổi!");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(view, "Lỗi hệ thống: " + ex.getMessage());
        }
    }

    private void clearForm() {
        view.getTxtPatientName().setText("");
        view.getTxtPatientPhone().setText("");
        view.getTxtDOB().setText("");
        view.getTxtAge().setText("");
        view.getTxtSymptoms().setText("");
        view.getTxtAppointmentDate().setText("");
        view.getCbDoctorName().removeAllItems();
        view.getCbDoctorName().addItem("--- Nhập ngày trước ---");
        view.getCbDoctorName().setEnabled(false);
    }
}