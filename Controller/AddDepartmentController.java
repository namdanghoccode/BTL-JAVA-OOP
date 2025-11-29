package Java_project.Controller;

import Java_project.Model.DepartmentDAO;
import Java_project.View.AddDepartmentView;
import javax.swing.*;

public class AddDepartmentController {
    private final AddDepartmentView view;
    private final DepartmentDAO dao;
    private final DepartmentController departmentController;
    private AddEmployeeController addEmployeeController;

    public AddDepartmentController(AddDepartmentView view, DepartmentDAO dao, DepartmentController departmentController) {
        this.view = view;
        this.dao = dao;
        this.departmentController = departmentController;

        attachListeners();
    }

    private void attachListeners() {
        view.getSaveButton().addActionListener(e -> saveDepartment());
        view.getCancelButton().addActionListener(e -> clearForm());
    }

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

            boolean success = dao.addDepartment(deptName, location);

            if (success) {
                JOptionPane.showMessageDialog(view, "New department added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();

                // Refresh bảng Department
                departmentController.loadData();

                // Refresh dropdown bên Employee nếu cần
                if (addEmployeeController != null) {
                    addEmployeeController.reloadDepartmentList();
                }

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