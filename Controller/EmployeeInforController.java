package Java_project.Controller;

import Java_project.View.EmployeeInforView;
import Java_project.Model.EmployeeDAO;
import javax.swing.table.TableModel;

public class EmployeeInforController {

    // View hiển thị bảng thông tin nhân viên
    private final EmployeeInforView view;
    // Đối tượng truy cập dữ liệu nhân viên
    private final EmployeeDAO model;

    // Khởi tạo controller và tải dữ liệu ban đầu
    public EmployeeInforController(EmployeeInforView view, EmployeeDAO model) {
        this.view = view;
        this.model = model;

        refreshEmployeeData();
    }

    // Tải lại dữ liệu từ CSDL và cập nhật hiển thị lên bảng
    public void refreshEmployeeData() {
        System.out.println("Đang tải dữ liệu nhân viên...");

        TableModel tableModel = model.getAllEmployees();

        if (tableModel != null) {
            view.setEmployeeTableModel(tableModel);
        } else {
            System.err.println("Không thể tải dữ liệu bảng nhân viên.");
        }
    }
}