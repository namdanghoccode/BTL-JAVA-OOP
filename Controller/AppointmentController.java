package Java_project.Controller;

import Java_project.Objects.Appointment;
import Java_project.Objects.PatientUser;
import Java_project.Model.AppointmentDAO;
import Java_project.Model.PatientUserDAO;
import Java_project.View.AddAppointmentView;

import javax.swing.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.List;

public class AppointmentController {
    private AddAppointmentView view;
    private AppointmentDAO appointmentDAO;
    private PatientUserDAO patientUserDAO;

    public AppointmentController(AddAppointmentView view, AppointmentDAO appointmentDAO) {
        this.view = view;
        this.appointmentDAO = appointmentDAO;
        this.patientUserDAO = new PatientUserDAO();

        initListeners();
    }

    private void initListeners() {
        // Cập nhật danh sách bác sĩ khi người dùng chọn xong ngày
        view.getTxtAppointmentDate().addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                updateDoctorList();
            }
        });

        view.getBtnBook().addActionListener(e -> handleBooking());
        view.getBtnCancel().addActionListener(e -> clearForm());
    }

    // Lấy danh sách bác sĩ rảnh dựa trên ngày hẹn
    private void updateDoctorList() {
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

            // 2. Validate dữ liệu đầu vào
            if (name.isEmpty() || phone.isEmpty() || dobStr.isEmpty() || dateStr.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Vui lòng điền đầy đủ thông tin!");
                return;
            }
            if (doctor.isEmpty() || !view.getCbDoctorName().isEnabled() || doctor.startsWith("Không")) {
                JOptionPane.showMessageDialog(view, "Vui lòng chọn bác sĩ hợp lệ!");
                return;
            }

            java.sql.Date dob = java.sql.Date.valueOf(dobStr);
            java.sql.Date appointDate = java.sql.Date.valueOf(dateStr);
            int age = Integer.parseInt(ageStr);

            // 3. Lấy ID của người dùng hiện tại từ Database
            String currentUsername = "patient"; // Cần thay thế bằng session thực tế
            PatientUser currentUser = patientUserDAO.getPatientUserByUsername(currentUsername);

            if (currentUser == null) {
                JOptionPane.showMessageDialog(view, "Lỗi: Không tìm thấy thông tin người dùng đang đăng nhập!");
                return;
            }

            int patientId = currentUser.getId();

            // 4. Tạo đối tượng Appointment và lưu vào CSDL
            Appointment appointment = new Appointment(
                    patientId,
                    name,
                    phone,
                    dob,
                    age,
                    symptoms,
                    doctor,
                    appointDate,
                    time
            );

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