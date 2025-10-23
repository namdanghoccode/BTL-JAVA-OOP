package Java_project.View;

import java.awt.*;

public class UpdateRoomView extends BaseRoomForm{
    public UpdateRoomView() {
        super("Update Room Info", "Update");

        // Trạng thái là cột tự động, không cho sửa
        statusCombo.setEnabled(false);
    }

    // Gán dữ liệu cho các trường khi tìm thấy phòng để cập nhật
    public void setRoomData(int id, String roomNo, String roomType, int price, int totalBeds, int availableBeds) {
        idField.setText(String.valueOf(id));
        roomNoField.setText(roomNo);
        roomTypeCombo.setSelectedItem(roomType);
        priceSpinner.setValue(price);
        totalBedsSpinner.setValue(totalBeds);
        availableBedsSpinner.setValue(availableBeds);
    }
}
