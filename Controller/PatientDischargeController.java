package Java_project.Controller;

import Java_project.Model.PatientDAO;
import Java_project.Model.RoomDAO;
import Java_project.Objects.Patient;
import Java_project.Objects.Room;
import Java_project.View.PatientDischargeView;

import javax.swing.*;
import java.sql.Date;
import java.time.temporal.ChronoUnit;

public class PatientDischargeController {
    // View xử lý xuất viện
    private final PatientDischargeView view;
    // DAO truy cập dữ liệu bệnh nhân
    private final PatientDAO patientDAO;
    // DAO truy cập dữ liệu phòng
    private final RoomDAO roomDAO;
    // Controller quản lý phòng (để làm mới bảng phòng)
    private final RoomController roomController;
    // Controller quản lý bệnh nhân (để làm mới bảng bệnh nhân)
    private final PatientController patientController;

    // Đối tượng bệnh nhân đang được xử lý
    private Patient currentPatient;

    public PatientDischargeController(PatientDischargeView view, PatientDAO patientDAO, RoomDAO roomDAO,
                                      RoomController roomController, PatientController patientController) {
        this.view = view;
        this.patientDAO = patientDAO;
        this.roomDAO = roomDAO;
        this.roomController = roomController;
        this.patientController = patientController;

        attachListeners();
    }

    // Gán sự kiện cho các nút Tính toán và Xuất viện
    private void attachListeners() {
        view.getCalculateButton().addActionListener(e -> calculateBill());
        view.getDischargeButton().addActionListener(e -> processDischarge());
    }

    // Tính toán hóa đơn dựa trên số ngày lưu trú và giá phòng
    private void calculateBill() {
        try {
            String idStr = view.getPatientIdField().getText();
            if (idStr.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Please enter Patient ID.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int patientId = Integer.parseInt(idStr);
            this.currentPatient = patientDAO.getPatientById(patientId);

            if (this.currentPatient == null) {
                JOptionPane.showMessageDialog(view, "Patient not found!", "Error", JOptionPane.ERROR_MESSAGE);
                view.resetForm();
                return;
            }

            Room room = roomDAO.getRoomByNumber(currentPatient.getRoom());

            if (room == null) {
                JOptionPane.showMessageDialog(view, "Room info not found for this patient.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Date admissionDate = currentPatient.getRegistrationDate();
            Date dischargeDate = new Date(System.currentTimeMillis());

            long daysBetween = ChronoUnit.DAYS.between(admissionDate.toLocalDate(), dischargeDate.toLocalDate());
            if (daysBetween == 0) daysBetween = 1;

            long totalAmount = daysBetween * room.getPrice();

            view.setInvoiceDetails(
                    currentPatient.getFirstName() + " " + currentPatient.getLastName(),
                    currentPatient.getRoom(),
                    admissionDate.toString(),
                    dischargeDate.toString(),
                    String.valueOf(room.getPrice()),
                    String.valueOf(daysBetween),
                    String.valueOf(totalAmount)
            );

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Invalid ID format.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Thực hiện quy trình xuất viện: cập nhật phòng và xóa bệnh nhân
    private void processDischarge() {
        if (currentPatient == null) return;

        int confirm = JOptionPane.showConfirmDialog(view,
                "Are you sure you want to discharge this patient and confirm payment?",
                "Confirm Discharge", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            boolean roomUpdated = roomDAO.updateRoomOnDischarge(currentPatient.getRoom());

            boolean patientDeleted = patientDAO.deletePatient(currentPatient.getPatientId());

            if (roomUpdated && patientDeleted) {
                JOptionPane.showMessageDialog(view, "Patient discharged successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                view.resetForm();

                roomController.loadData();
                patientController.loadData();
            } else {
                JOptionPane.showMessageDialog(view, "Error during discharge process.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}