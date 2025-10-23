package Java_project.Controller;

import Java_project.Model.RoomDAO;
import Java_project.View.RoomView;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;

public class RoomController {
    private RoomView view;
    private RoomDAO dao;

    public RoomController(RoomView view, RoomDAO dao) {
        this.view = view;
        this.dao = dao;
    }

    /**
     * This public method is called by ReceptionController
     * when the user clicks the "All Room Info" button.
     */
    public void loadData() {
        try {
            // 1. Call DAO to get data (already as a TableModel)
            // (Based on the RoomDAO.java you provided, this method throws SQLException)
            DefaultTableModel model = dao.getAllRooms();

            // 2. Update the JTable in the View with the new model
            view.getRoomTable().setModel(model);

        } catch (SQLException ex) {
            // 3. If there is an error (DB down, wrong password, etc.),
            // show an error message to the user.
            ex.printStackTrace(); // Print stack trace to console for debugging
            JOptionPane.showMessageDialog(
                    view, // Display on top of the view's panel
                    "Error loading data from the database:\n" + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}