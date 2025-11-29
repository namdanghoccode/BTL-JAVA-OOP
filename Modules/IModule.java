package Java_project.Modules;

import Java_project.Controller.MainBaseController;
import java.util.Map;

// Interface chung cho các Module chức năng
// T: Controller điều hướng chính (Admin, Patient, hoặc Doctor)
public interface IModule<T extends MainBaseController> {

    // Đăng ký hành động (sự kiện) cho các nút trên Menu
    void registerActions(Map<String, Runnable> actionMap, T mainController);

    // Khởi tạo các View và Controller con bên trong Module
    void initialize();
}