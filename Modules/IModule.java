package Java_project.Modules;

import Java_project.Controller.ReceptionBaseController;
import java.util.Map;

// T ở đây sẽ là Controller cụ thể (Admin, Patient, hoặc Doctor)
public interface IModule<T extends ReceptionBaseController> {

    // Hàm này giúp Module tự khai báo các nút bấm và hành động tương ứng
    void registerActions(Map<String, Runnable> actionMap, T mainController);

    // Hàm này để khởi tạo các view/controller con bên trong module
    void initialize();
}
