package Java_project.Controller;

import Java_project.View.ReceptionBaseView;
import Java_project.View.LogoutView; // Import view chung mới
import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public abstract class ReceptionBaseController {
    protected ReceptionBaseView view;
    protected Map<String, Runnable> actionMap;

    public ReceptionBaseController(ReceptionBaseView view) {
        this.view = view;
        this.actionMap = new HashMap<>();
    }

    protected void initController() {
        actionMap.put("Logout", this::handleLogout);
        new ButtonController(view.getNavigationPanel().getButtonMap(), actionMap).attachListeners();
        view.setVisible(true);
    }

    protected void handleLogout() {
        // Sử dụng LogoutView chung
        LogoutView dialog = new LogoutView(view.getFrame());

        // Gọi LogoutController chung
        new LogoutController(dialog, view.getFrame(), getOnLogoutAction());

        dialog.setVisible(true);
    }

    protected abstract Runnable getOnLogoutAction();

    public void showPanelInContentArea(JPanel newPanel) {
        this.view.getContentPanel().showPanel(newPanel);
    }
}