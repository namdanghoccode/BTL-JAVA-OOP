package Java_project.Controller;

import Java_project.Objects.Employee;
import Java_project.Model.EmployeeDAO;
import Java_project.View.DoctorUpdateInfoView;

import javax.swing.*;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DoctorUpdateInfoController {

    // View cập nhật thông tin bác sĩ
    private final DoctorUpdateInfoView view;
    // Đối tượng truy cập dữ liệu
    private final EmployeeDAO dao;

    public DoctorUpdateInfoController(DoctorUpdateInfoView view, EmployeeDAO dao) {
        this.view = view;
        this.dao = dao;

        this.view.getSaveButton().addActionListener(e -> handleUpdate());
    }

    // Xử lý cập nhật thông tin cá nhân và mật khẩu
    private void handleUpdate() {
        try {
            String id = view.getIdNumberField().getText().trim();
            String name = view.getNameField().getText().trim();
            String address = view.getAddressField().getText().trim();
            String gender = view.getSelectedGender();
            String dobString = view.getDobField().getText().trim();

            String newPass = view.getNewPassword().trim();

            if (name.isEmpty() || address.isEmpty() || dobString.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Vui lòng không để trống thông tin cá nhân!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (newPass.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Mật khẩu không được để trống! Hãy nhập mật khẩu mới hoặc nhập lại mật khẩu cũ.", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Date dob;
            try {
                LocalDate localDate = LocalDate.parse(dobString, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                dob = Date.valueOf(localDate);
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(view, "Ngày sinh sai định dạng (yyyy-MM-dd)!", "Lỗi định dạng", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Employee empToUpdate = new Employee(
                    id,
                    name,
                    address,
                    gender,
                    dob,
                    null,
                    null,
                    null,
                    null,
                    newPass
            );

            boolean success = dao.updateEmployeeWithPassword(empToUpdate);

            if (success) {
                JOptionPane.showMessageDialog(view, "Cập nhật thông tin & Mật khẩu thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(view, "Cập nhật thất bại. Vui lòng thử lại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(view, "Lỗi hệ thống: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}