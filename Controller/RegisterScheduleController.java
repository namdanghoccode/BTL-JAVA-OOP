package Java_project.Controller;

import Java_project.Pattern.Employee;
import Java_project.Model.EmployeeDAO;
import Java_project.Model.ScheduleDAO;
import Java_project.View.RegisterScheduleView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RegisterScheduleController {

    private final RegisterScheduleView view;
    private final ScheduleDAO dao;
    private final EmployeeDAO employeeDao;

    // [QUAN TRỌNG] Biến này lưu ID bác sĩ đăng nhập (Được truyền vào từ Module)
    private final String currentDoctorId;

    // Constructor nhận đủ 4 tham số
    public RegisterScheduleController(RegisterScheduleView view, ScheduleDAO dao, EmployeeDAO employeeDao, String doctorId) {
        this.view = view;
        this.dao = dao;
        this.employeeDao = employeeDao;
        this.currentDoctorId = doctorId; // Gán giá trị động

        attachListeners();
    }

    private void attachListeners() {
        view.getSaveButton().addActionListener(e -> saveSchedule());
        view.getCancelButton().addActionListener(e -> {
            // Khi bấm Back/Cancel -> Load lại chế độ Xem cho an toàn
            loadDataForViewMode();
            view.setFormTitle("My Schedule (Read-Only)");
        });
    }

    // ==================================================================
    // HÀM 1: DÙNG CHO NÚT 'REGISTER' VÀ 'UPDATE' (HIỆN CHECKBOX)
    // ==================================================================
    public void loadDataForEditMode() {
        try {
            // 1. Báo cho View chuyển sang chế độ Sửa (Cột 2 là Boolean)
            view.setTableToEditMode();

            // 2. Lấy dữ liệu
            List<String> days = dao.getAllDays();
            Map<String, Boolean> schedule = dao.getSchedule(currentDoctorId);

            // 3. Đổ dữ liệu vào bảng
            DefaultTableModel model = (DefaultTableModel) view.getScheduleTable().getModel();
            model.setRowCount(0);

            for (String day : days) {
                // Kiểm tra xem trong database ngày này có true không
                boolean isChecked = schedule.containsKey(day) && schedule.get(day);
                // Thêm dòng: [Tên ngày, Boolean]
                model.addRow(new Object[]{day, isChecked});
            }

            // 4. Cập nhật tên bác sĩ
            updateDoctorName();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ==================================================================
    // HÀM 2: DÙNG CHO NÚT 'SCHEDULE' (HIỆN CHỮ)
    // ==================================================================
    public void loadDataForViewMode() {
        try {
            // 1. Báo cho View chuyển sang chế độ Xem (Cột 2 là String)
            view.setTableToViewMode();

            // 2. Lấy dữ liệu
            List<String> days = dao.getAllDays();
            Map<String, Boolean> schedule = dao.getSchedule(currentDoctorId);

            // 3. Đổ dữ liệu vào bảng
            DefaultTableModel model = (DefaultTableModel) view.getScheduleTable().getModel();
            model.setRowCount(0);

            for (String day : days) {
                boolean isWorking = schedule.containsKey(day) && schedule.get(day);

                // Logic: Nếu true thì hiện chữ, false để trống
                String statusText = isWorking ? "Có lịch làm" : "";

                // Thêm dòng: [Tên ngày, String]
                model.addRow(new Object[]{day, statusText});
            }

            // 4. Cập nhật tên bác sĩ
            updateDoctorName();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // --- CÁC HÀM TIỆN ÍCH KHÁC ---

    private void updateDoctorName() {
        Employee emp = employeeDao.getEmployeeById(currentDoctorId);
        if (emp != null) {
            view.setDoctorName(emp.getName());
        } else {
            view.setDoctorName("ID: " + currentDoctorId);
        }
    }

    public boolean hasScheduleData() {
        Map<String, Boolean> s = dao.getSchedule(currentDoctorId);
        return s != null && !s.isEmpty();
    }

    public void setViewTitle(String title) {
        view.setFormTitle(title);
    }

    private void saveSchedule() {
        DefaultTableModel model = (DefaultTableModel) view.getScheduleTable().getModel();
        Map<String, Boolean> scheduleMap = new HashMap<>();

        for (int i = 0; i < model.getRowCount(); i++) {
            String day = (String) model.getValueAt(i, 0);
            // Vì đang ở EditMode nên lấy về là Boolean
            Boolean isAvailable = (Boolean) model.getValueAt(i, 1);
            scheduleMap.put(day, isAvailable);
        }

        boolean success = dao.saveDoctorSchedule(currentDoctorId, scheduleMap);

        if (success) {
            JOptionPane.showMessageDialog(view, "Lưu thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            // Lưu xong chuyển về chế độ xem
            loadDataForViewMode();
            view.setFormTitle("My Schedule");
        } else {
            JOptionPane.showMessageDialog(view, "Lưu thất bại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}