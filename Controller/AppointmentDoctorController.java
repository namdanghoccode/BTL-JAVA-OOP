package Java_project.Controller;

import Java_project.Model.AppointmentDAO;
import Java_project.Model.DoctorUserDAO;
import Java_project.Objects.Employee;
import Java_project.Model.EmployeeDAO;
import Java_project.View.AppointmentDoctorView;

import javax.swing.*;

public class AppointmentDoctorController {

    private final AppointmentDoctorView view;
    private final AppointmentDAO appointmentDAO;
    private final EmployeeDAO employeeDAO;

    public AppointmentDoctorController(AppointmentDoctorView view) {
        this.view = view;
        this.appointmentDAO = new AppointmentDAO();
        this.employeeDAO = new EmployeeDAO();

        loadData();
    }

    // Tải danh sách cuộc hẹn của bác sĩ đang đăng nhập
    private void loadData() {
        String currentUsername = DoctorUserDAO.getCurrentUsername();

        if (currentUsername == null || currentUsername.isEmpty()) {
            return;
        }

        Employee emp = employeeDAO.getEmployeeByUsername(currentUsername);

        if (emp != null) {
            String realName = emp.getName();
            // Lấy dữ liệu lịch hẹn theo tên bác sĩ và hiển thị lên bảng
            view.getTable().setModel(appointmentDAO.getAppointmentsByDoctor(realName));
        } else {
            JOptionPane.showMessageDialog(view, "Không tìm thấy thông tin bác sĩ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}