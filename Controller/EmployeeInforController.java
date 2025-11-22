// Đặt file này trong: hospital_management/Controller/
package hospital_management.Controller;

import hospital_management.View.EmployeeInforView;
import hospital_management.Model.EmployeeDAO;
import javax.swing.table.TableModel;

/**
 * Controller này quản lý View hiển thị BẢNG thông tin nhân viên (EmployeeInforView).
 * Nhiệm vụ chính là gọi DAO để lấy dữ liệu và nạp vào JTable của View.
 */
public class EmployeeInforController {
    
    private final EmployeeInforView view;
    private final EmployeeDAO model;

    /**
     * Constructor: Khởi tạo và tải dữ liệu lần đầu.
     */
    public EmployeeInforController(EmployeeInforView view, EmployeeDAO model) {
        this.view = view;
        this.model = model;
        
        // Tải dữ liệu lần đầu ngay khi khởi tạo
        refreshEmployeeData(); 
    }

    /**
     * PHƯƠNG THỨC QUAN TRỌNG: Tải (hoặc tải lại) dữ liệu từ DAO.
     * Phương thức này được gọi bởi ReceptionController.
     */
    public void refreshEmployeeData() {
        System.out.println("Đang tải dữ liệu nhân viên...");
        
        // 1. Gọi Model để lấy TableModel (nhờ thư viện DbUtils)
        TableModel tableModel = model.getAllEmployees();
        
        // 2. Gửi TableModel cho View để hiển thị
        if (tableModel != null) {
            view.setEmployeeTableModel(tableModel);
        } else {
            System.err.println("Không thể tải dữ liệu bảng nhân viên.");
            // (Bạn có thể thêm JOptionPane ở đây nếu muốn)
        }
    }
}