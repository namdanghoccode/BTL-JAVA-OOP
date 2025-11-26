package Java_project.Modules;

import Java_project.Controller.ReceptionAdminController;
import java.util.Map;

public interface IModule {
    // Hàm này giúp Module tự khai báo các nút bấm và hành động tương ứng vào Controller chính
    void registerActions(Map<String, Runnable> actionMap, ReceptionAdminController mainController);

    // Hàm này để khởi tạo các view/controller con bên trong module (nếu chưa làm trong constructor)
    void initialize();
}
