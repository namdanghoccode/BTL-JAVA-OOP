// TÊN FILE: ReceptionController.java
package hospital_management.Controller;

import hospital_management.View.*;
import hospital_management.Model.*;
import hospital_management.Controller.*; 

import java.util.Map;
import java.util.HashMap;
import java.util.LinkedHashMap;
import javax.swing.JButton; 
import javax.swing.JPanel; 

public class ReceptionController {
    
    // (Các khai báo biến giữ nguyên)
    private final ReceptionView receptionView; 
    private final Map<String, Runnable> actionMap;
    private final ButtonController buttonController;
    private EmployeeDAO employeeDAO;
    private DepartmentDAO departmentDAO;
    private EmployeeInforView employeeInforView;
    private EmployeeInforController employeeInforController; 
    private AddEmployeeView addEmployeeView;
    private AddEmployeeController addEmployeeController;
    private DeleteEmployeeView deleteEmployeeView;
    private DeleteEmployeeController deleteEmployeeController;
    private FindIdEmployeeForUdpateView findEmployeeView;
    private FindIdEmployeeForUdpateController findEmployeeController;
    private UpdateEmployeeView updateEmployeeView;
    private UpdateEmployeeController updateEmployeeController;
    private DepartmentView departmentView;
    private DepartmentController departmentController;
    private AddDepartmentView addDepartmentView;
    private AddDepartmentController addDepartmentController;
    private DeleteDepartmentView deleteDepartmentView;
    private DeleteDepartmentController deleteDepartmentController;
    private FindForUpdateDepartmentView findDepartmentView;
    private FindForUpdateDepartmentController findDepartmentController;
    private UpdateDepartmentView updateDepartmentView;
    private UpdateDepartmentController updateDepartmentController;

    /**
     * HÀM KHỞI TẠO CHÍNH (CONSTRUCTOR)
     */
    public ReceptionController() {
        this.receptionView = new ReceptionView();
        
        // 1. Khởi tạo DAOs
        initializeDAOs();
        
        // 2. (SỬA ĐỔI) Đảo thứ tự
        // Phải khởi tạo Employee Modules TRƯỚC
        // vì Department Modules cần (Add/Update)EmployeeController
        initializeEmployeeModules();   // <-- CHẠY TRƯỚC
        initializeDepartmentModules(); // <-- CHẠY SAU
        
        // 3. Khởi tạo Action Map
        this.actionMap = new HashMap<>();
        populateEmployeeActionMap();
        populateDepartmentActionMap(); 
        
        // 4. Lấy Button Map từ View
        LinkedHashMap<String, JButton> buttonMap = 
            this.receptionView.getNavigationPanel().getButtonMap();
        
        // 5. Khởi tạo ButtonController
        this.buttonController = new ButtonController(buttonMap, actionMap);
        this.buttonController.attachListeners();
        
        // 6. Hiển thị
        this.receptionView.setVisible(true);
    }

    /**
     * Khởi tạo DAOs (Giữ nguyên)
     */
    private void initializeDAOs() {
        this.employeeDAO = new EmployeeDAO();
        this.departmentDAO = new DepartmentDAO();
    }

    /**
     * Khởi tạo Employee Modules (Giữ nguyên)
     */
    private void initializeEmployeeModules() {
        this.employeeInforView = new EmployeeInforView();
        this.employeeInforController = new EmployeeInforController(this.employeeInforView, this.employeeDAO);

        this.addEmployeeView = new AddEmployeeView();
        this.addEmployeeController = new AddEmployeeController(
            this.addEmployeeView, 
            this.employeeDAO, 
            this.departmentDAO, 
            this.departmentController // departmentController có thể là null ở đây, xem ghi chú*
        );

        this.deleteEmployeeView = new DeleteEmployeeView();
        this.deleteEmployeeController = new DeleteEmployeeController(this.deleteEmployeeView, this.employeeDAO);
        
        this.findEmployeeView = new FindIdEmployeeForUdpateView();
        this.updateEmployeeView = new UpdateEmployeeView(); 
        this.updateEmployeeController = new UpdateEmployeeController(
            this.updateEmployeeView, 
            this.employeeDAO,
            this.departmentDAO,
            this.departmentController // departmentController có thể là null ở đây, xem ghi chú*
        );
        
        this.findEmployeeController = new FindIdEmployeeForUdpateController(this.findEmployeeView, this.employeeDAO, this);
    }
    
    /**
     * Khởi tạo Department Modules (SỬA ĐỔI)
     */
    private void initializeDepartmentModules() {
        // --- Module "All Department Info" ---
        this.departmentView = new DepartmentView();
        this.departmentController = new DepartmentController(this.departmentView, this.departmentDAO);

        // --- Module "Add Department" ---
        this.addDepartmentView = new AddDepartmentView();
        // (SỬA ĐỔI) Truyền thêm 2 controller
        this.addDepartmentController = new AddDepartmentController(
            this.addDepartmentView, 
            this.departmentDAO, 
            this.departmentController,
            this.addEmployeeController,    // <-- Tiêm AddEmployeeController
            this.updateEmployeeController  // <-- Tiêm UpdateEmployeeController
        );

        // --- Module "Delete Department" ---
        this.deleteDepartmentView = new DeleteDepartmentView();
        // (SỬA LẠI TỪ BƯỚC TRƯỚC)
        this.deleteDepartmentController = new DeleteDepartmentController(
            this.deleteDepartmentView, 
            this.departmentDAO, 
            this.departmentController,
            this.employeeDAO,
            this.employeeInforController
        );
        
        // --- Module "Update" (Luồng 2 bước) ---
        this.findDepartmentView = new FindForUpdateDepartmentView();
        this.updateDepartmentView = new UpdateDepartmentView();
        this.updateDepartmentController = new UpdateDepartmentController(this.updateDepartmentView, this.departmentDAO, this.departmentController);
        
        this.findDepartmentController = new FindForUpdateDepartmentController(this.findDepartmentView, this.departmentDAO, this);
    
        // *Ghi chú: Giờ departmentController đã được tạo (ở trên),
        // chúng ta cần cập nhật lại nó cho các Employee Controller
        // (Đây là cách giải quyết vấn đề phụ thuộc vòng)
        this.addEmployeeController = new AddEmployeeController(
            this.addEmployeeView, 
            this.employeeDAO, 
            this.departmentDAO, 
            this.departmentController // Giờ đã có giá trị
        );
        this.updateEmployeeController = new UpdateEmployeeController(
            this.updateEmployeeView, 
            this.employeeDAO,
            this.departmentDAO,
            this.departmentController // Giờ đã có giá trị
        );
    }
    
    // (Các hàm populate, showPanel, v.v. giữ nguyên như cũ)

    private void populateEmployeeActionMap() {
        actionMap.put("All Employee Info", () -> {
            this.employeeInforController.refreshEmployeeData(); 
            showPanelInContentArea(this.employeeInforView);
        });
        actionMap.put("Add Employee", () -> {
            this.addEmployeeView.clearForm(); 
            showPanelInContentArea(this.addEmployeeView);
        });
        actionMap.put("Update Employee", () -> {
            this.findEmployeeView.clearForm(); 
            showPanelInContentArea(this.findEmployeeView);
        });
        actionMap.put("Delete Employee", () -> {
            this.deleteEmployeeView.clearForm(); 
            showPanelInContentArea(this.deleteEmployeeView);
        });
        actionMap.put("Logout", this::showLogoutDialog);
    }
    
    private void populateDepartmentActionMap() {
        actionMap.put("All Department Info", () -> {
            this.departmentController.loadData(); 
            showPanelInContentArea(this.departmentView);
        });
        actionMap.put("Add Department", () -> {
            showPanelInContentArea(this.addDepartmentView);
        });
        actionMap.put("Update Department", () -> {
            this.findDepartmentView.resetForm(); 
            showPanelInContentArea(this.findDepartmentView);
        });
        actionMap.put("Delete Department", () -> {
            this.deleteDepartmentView.resetForm(); 
            showPanelInContentArea(this.deleteDepartmentView);
        });
    }

    public void showPanelInContentArea(JPanel newPanel) {
        this.receptionView.getContentPanel().showPanel(newPanel);
    }
    
    public void showUpdateFormForEmployee(String employeeId) {
        this.updateEmployeeController.loadEmployeeData(employeeId);
        showPanelInContentArea(this.updateEmployeeView);
    }
    
    public UpdateDepartmentView getUpdateDepartmentView() {
        return this.updateDepartmentView;
    }
    
    private void showLogoutDialog() {
        LogoutView lv = new LogoutView(receptionView.getFrame());
        new LogoutController(lv, this.receptionView);
        lv.setVisible(true);
    }
}