package Java_project.Controller;

import Java_project.Objects.Employee;
import Java_project.Model.EmployeeDAO;
import Java_project.Model.ScheduleDAO;
import Java_project.View.RegisterScheduleView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RegisterScheduleController {

    // View đăng ký lịch làm việc
    private final RegisterScheduleView view;
    // DAO tương tác dữ liệu lịch
    private final ScheduleDAO dao;
    // DAO tương tác dữ liệu nhân viên (để lấy tên)
    private final EmployeeDAO employeeDao;

    // ID bác sĩ hiện tại
    private final String currentDoctorId;

    public RegisterScheduleController(RegisterScheduleView view, ScheduleDAO dao, EmployeeDAO employeeDao, String doctorId) {
        this.view = view;
        this.dao = dao;
        this.employeeDao = employeeDao;
        this.currentDoctorId = doctorId;

        attachListeners();
    }

    private void attachListeners() {
        view.getSaveButton().addActionListener(e -> saveSchedule());
        view.getCancelButton().addActionListener(e -> {
            loadDataForViewMode();
            view.setFormTitle("My Schedule (Read-Only)");
        });
    }

    // Tải dữ liệu để chỉnh sửa (Checkbox)
    public void loadDataForEditMode() {
        try {
            view.setTableToEditMode();

            List<String> days = dao.getAllDays();
            Map<String, Boolean> schedule = dao.getSchedule(currentDoctorId);

            DefaultTableModel model = (DefaultTableModel) view.getScheduleTable().getModel();
            model.setRowCount(0);

            for (String day : days) {
                boolean isChecked = schedule.containsKey(day) && schedule.get(day);
                model.addRow(new Object[]{day, isChecked});
            }

            updateDoctorName();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Tải dữ liệu để xem (Text)
    public void loadDataForViewMode() {
        try {
            view.setTableToViewMode();

            List<String> days = dao.getAllDays();
            Map<String, Boolean> schedule = dao.getSchedule(currentDoctorId);

            DefaultTableModel model = (DefaultTableModel) view.getScheduleTable().getModel();
            model.setRowCount(0);

            for (String day : days) {
                boolean isWorking = schedule.containsKey(day) && schedule.get(day);

                String statusText = isWorking ? "Có lịch làm" : "";

                model.addRow(new Object[]{day, statusText});
            }

            updateDoctorName();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Cập nhật tên bác sĩ hiển thị trên view
    private void updateDoctorName() {
        Employee emp = employeeDao.getEmployeeById(currentDoctorId);
        if (emp != null) {
            view.setDoctorName(emp.getName());
        } else {
            view.setDoctorName("ID: " + currentDoctorId);
        }
    }

    // Kiểm tra bác sĩ đã có lịch chưa
    public boolean hasScheduleData() {
        Map<String, Boolean> s = dao.getSchedule(currentDoctorId);
        return s != null && !s.isEmpty();
    }

    public void setViewTitle(String title) {
        view.setFormTitle(title);
    }

    // Lưu lịch làm việc vào CSDL
    private void saveSchedule() {
        DefaultTableModel model = (DefaultTableModel) view.getScheduleTable().getModel();
        Map<String, Boolean> scheduleMap = new HashMap<>();

        for (int i = 0; i < model.getRowCount(); i++) {
            String day = (String) model.getValueAt(i, 0);
            Boolean isAvailable = (Boolean) model.getValueAt(i, 1);
            scheduleMap.put(day, isAvailable);
        }

        boolean success = dao.saveDoctorSchedule(currentDoctorId, scheduleMap);

        if (success) {
            JOptionPane.showMessageDialog(view, "Lưu thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            loadDataForViewMode();
            view.setFormTitle("My Schedule");
        } else {
            JOptionPane.showMessageDialog(view, "Lưu thất bại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}