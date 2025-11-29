package Java_project.Controller;

import Java_project.Objects.Employee;
import Java_project.View.FindIdEmployeeForUdpateView;
import Java_project.View.UpdateEmployeeView;
import Java_project.Model.EmployeeDAO;

import javax.swing.*;
import java.awt.Container;

public class FindForUdpateEmployeeController {

    // View tìm kiếm nhân viên
    private final FindIdEmployeeForUdpateView findView;
    // View cập nhật thông tin nhân viên
    private final UpdateEmployeeView updateView;
    // Đối tượng truy cập dữ liệu nhân viên
    private final EmployeeDAO employeeDAO;

    public FindForUdpateEmployeeController(FindIdEmployeeForUdpateView findView,
                                           UpdateEmployeeView updateView,
                                           EmployeeDAO employeeDAO) {
        this.findView = findView;
        this.updateView = updateView;
        this.employeeDAO = employeeDAO;

        initListeners();
    }

    // Gán sự kiện cho nút tìm kiếm
    private void initListeners() {
        this.findView.getFindButton().addActionListener(e -> handleFindEmployee());
    }

    // Xử lý tìm kiếm nhân viên và chuyển màn hình
    private void handleFindEmployee() {
        String idNumber = findView.getIdNumberField().getText().trim();

        if (idNumber.isEmpty()) {
            JOptionPane.showMessageDialog(findView, "Vui lòng nhập ID nhân viên!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Employee foundEmployee = employeeDAO.getEmployeeById(idNumber);

        if (foundEmployee != null) {
            String dobStr = (foundEmployee.getDob() != null) ? foundEmployee.getDob().toString() : "";

            updateView.setEmployeeData(
                    foundEmployee.getId(),
                    foundEmployee.getName(),
                    dobStr,
                    foundEmployee.getGender(),
                    foundEmployee.getAddress(),
                    foundEmployee.getPosition(),
                    foundEmployee.getDeptName(),
                    foundEmployee.getSalary()
            );

            switchPanel(findView, updateView);

        } else {
            JOptionPane.showMessageDialog(findView, "Không tìm thấy nhân viên có ID: " + idNumber, "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Hàm tiện ích để chuyển đổi giữa các Panel
    private void switchPanel(JPanel currentPanel, JPanel nextPanel) {
        Container parent = currentPanel.getParent();
        if (parent != null) {
            parent.removeAll();
            parent.add(nextPanel);
            parent.revalidate();
            parent.repaint();
        }
    }
}