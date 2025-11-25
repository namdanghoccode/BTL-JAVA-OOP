package Java_project.Controller;

// [QUAN TRỌNG] Sửa dòng import này: Dùng Model.Employee thay vì Pattern.Employee
import Java_project.Model.Employee;

import Java_project.View.FindIdEmployeeForUdpateView;
import Java_project.View.UpdateEmployeeView;
import Java_project.Model.EmployeeDAO;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.Container;

public class FindForUdpateEmployeeController {

    private final FindIdEmployeeForUdpateView findView;
    private final UpdateEmployeeView updateView;
    private final EmployeeDAO employeeDAO;

    public FindForUdpateEmployeeController(FindIdEmployeeForUdpateView findView,
                                           UpdateEmployeeView updateView,
                                           EmployeeDAO employeeDAO) {
        this.findView = findView;
        this.updateView = updateView;
        this.employeeDAO = employeeDAO;

        initListeners();
    }

    private void initListeners() {
        // Lắng nghe sự kiện nút "Find Employee ID"
        this.findView.getFindButton().addActionListener(e -> handleFindEmployee());
    }

    private void handleFindEmployee() {
        String idNumber = findView.getIdNumberField().getText().trim();

        if (idNumber.isEmpty()) {
            JOptionPane.showMessageDialog(findView, "Vui lòng nhập ID nhân viên!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Gọi DAO lấy nhân viên (Lúc này nó trả về Model.Employee)
        Employee foundEmployee = employeeDAO.getEmployeeById(idNumber);

        if (foundEmployee != null) {
            // Chuyển dữ liệu từ Entity sang View để hiển thị
            // Lưu ý: convert java.sql.Date sang String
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

            // Chuyển màn hình từ FindView sang UpdateView
            switchPanel(findView, updateView);

        } else {
            JOptionPane.showMessageDialog(findView, "Không tìm thấy nhân viên có ID: " + idNumber, "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Hàm tiện ích để chuyển đổi Panel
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