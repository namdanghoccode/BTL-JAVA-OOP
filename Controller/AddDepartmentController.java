// TÊN FILE: AddDepartmentController.java
package hospital_management.Controller;

import hospital_management.Model.DepartmentDAO;
import hospital_management.View.AddDepartmentView;
// THÊM MỚI (1): Import 2 controller
import hospital_management.Controller.AddEmployeeController;
import hospital_management.Controller.UpdateEmployeeController;

import javax.swing.*;

public class AddDepartmentController {
    private final AddDepartmentView view;
    private final DepartmentDAO dao;
    private final DepartmentController departmentController;
    
    // THÊM MỚI (2): Khai báo 2 controller
    private final AddEmployeeController addEmployeeController;
    private final UpdateEmployeeController updateEmployeeController;

    // SỬA ĐỔI (3): Cập nhật Constructor
    public AddDepartmentController(AddDepartmentView view, DepartmentDAO dao, 
                                 DepartmentController departmentController,
                                 AddEmployeeController addEmployeeController,
                                 UpdateEmployeeController updateEmployeeController) {
        this.view = view;
        this.dao = dao;
        this.departmentController = departmentController;
        // Gán 2 controller mới
        this.addEmployeeController = addEmployeeController;
        this.updateEmployeeController = updateEmployeeController;

        attachListeners();
    }

    private void attachListeners() {
        view.getSaveButton().addActionListener(e -> saveDepartment());
        view.getCancelButton().addActionListener(e -> clearForm());
    }

    /**
     * Sửa đổi (4): Thêm logic refresh
     */
    private void saveDepartment() {
        try {
            String deptName = view.getDeptNameField().getText();
            String location = view.getLocationField().getText();

            if (deptName == null || deptName.trim().isEmpty()) {
                JOptionPane.showMessageDialog(view, "Please enter the Department Name.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (location == null || location.trim().isEmpty()) {
                JOptionPane.showMessageDialog(view, "Please enter the Location.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // (Phần code cũ của bạn)
            String defaultHeadDoctorName = "N/A";
            int defaultHeadDoctorID = 0;

            boolean success = dao.addDepartment(deptName, location);

            if (success) {
                JOptionPane.showMessageDialog(view, "New department added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm(); 

                // Refresh bảng Department (Giữ nguyên)
                departmentController.loadData();

                // ===============================================
                // (THÊM MỚI) Refresh các JComboBox
                // ===============================================
                if (addEmployeeController != null) {
                    addEmployeeController.loadDepartmentNames();
                    System.out.println("LOG: Đã làm mới JComboBox trong AddEmployeeView.");
                }
                if (updateEmployeeController != null) {
                    updateEmployeeController.loadDepartmentNames();
                    System.out.println("LOG: Đã làm mới JComboBox trong UpdateEmployeeView.");
                }
                // ===============================================
                
            } else {
                JOptionPane.showMessageDialog(view, "Failed to add department. (Department Name may already exist)", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "An error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void clearForm() {
        view.getDeptNameField().setText("");
        view.getLocationField().setText("");
    }
}