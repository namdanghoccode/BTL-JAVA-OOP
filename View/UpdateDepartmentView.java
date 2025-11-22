package hospital_management.View;

import java.awt.*;
import javax.swing.JTextField; // Cần thiết nếu dùng các phương thức của JTextField

public class UpdateDepartmentView extends BaseDepartmentForm {

    /**
     * Constructor
     */
    public UpdateDepartmentView() {
        super("Update Department Info", "Update");

        // Trong chức năng Update, Dept ID là khóa chính, không được sửa
        deptIDField.setEditable(false);
        deptIDField.setBackground(disabledBgColor); // Đặt màu nền xám để biểu thị không sửa được
    }

    /**
     * Gán dữ liệu cho các trường khi tìm thấy phòng ban để cập nhật.
     * Dữ liệu nhận vào phải khớp với cấu trúc Department đã được đơn giản hóa.
     * * @param deptID Mã phòng ban
     * @param deptName Tên phòng ban
     * @param location Vị trí
     */
    public void setDepartmentData(int deptID, String deptName, String location) {
        // Gán dữ liệu cho các trường
        deptIDField.setText(String.valueOf(deptID));
        deptNameField.setText(deptName);
        // Lưu ý: Đã bỏ HeadDoctorNameField và HeadDoctorIDField
        locationField.setText(location);

        // Đảm bảo DeptID luôn không cho sửa
        deptIDField.setEditable(false);
    }
}