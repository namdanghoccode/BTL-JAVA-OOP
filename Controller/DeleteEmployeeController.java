package Java_project.Controller;

import Java_project.View.DeleteEmployeeView;
import Java_project.Model.EmployeeDAO;
import javax.swing.JOptionPane;

public class DeleteEmployeeController {

    private final DeleteEmployeeView view;
    private final EmployeeDAO model;

    public DeleteEmployeeController(DeleteEmployeeView view, EmployeeDAO model) {
        this.view = view;
        this.model = model;

        attachListeners();
    }

    private void attachListeners() {
        view.getDeleteButton().addActionListener(e -> handleDeleteEmployee());
    }

    private void handleDeleteEmployee() {
        String idNumber = view.getIdNumberField().getText().trim();

        if (idNumber.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập ID nhân viên cần xóa.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Xác nhận trước khi xóa
        int confirmation = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc chắn muốn xóa nhân viên có ID: " + idNumber + "?\n(Hành động này không thể hoàn tác)",
                "Xác nhận Xóa",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        // Thực thi xóa trong database
        boolean success = model.deleteEmployeeById(idNumber);

        if (success) {
            JOptionPane.showMessageDialog(view, "Đã xóa thành công nhân viên ID: " + idNumber, "Thành công", JOptionPane.INFORMATION_MESSAGE);
            view.clearForm();
        } else {
            JOptionPane.showMessageDialog(view, "Xóa thất bại. ID nhân viên: " + idNumber + " không tồn tại.", "Thất bại", JOptionPane.ERROR_MESSAGE);
        }
    }
}