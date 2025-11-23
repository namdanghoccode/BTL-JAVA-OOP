package Java_project.Pattern;

import Java_project.View.*;
import Java_project.Model.*;
import Java_project.Controller.*;

public class ReceptionModuleFactory {

    /**
     * Phương thức này chịu trách nhiệm khởi tạo tất cả các module con
     * và "tiêm" (inject) chúng vào ReceptionController.
     */
    public static void configureModules(ReceptionController mainCtx, EmployeeDAO eDAO, DepartmentDAO dDAO, RoomDAO rDAO) {

        // --- BƯỚC 1: Khởi tạo Department Cơ bản ---
        DepartmentView deptView = new DepartmentView();
        DepartmentController deptCtrl = new DepartmentController(deptView, dDAO);

        // Set vào Main Controller
        mainCtx.setDepartmentModule(deptCtrl, deptView);

        // --- BƯỚC 2: Khởi tạo Employee Modules ---
        EmployeeInforView empInfoView = new EmployeeInforView();
        EmployeeInforController empInfoCtrl = new EmployeeInforController(empInfoView, eDAO);

        AddEmployeeView addEmpView = new AddEmployeeView();
        AddEmployeeController addEmpCtrl = new AddEmployeeController(addEmpView, eDAO, dDAO, deptCtrl);

        DeleteEmployeeView delEmpView = new DeleteEmployeeView();
        DeleteEmployeeController delEmpCtrl = new DeleteEmployeeController(delEmpView, eDAO);

        FindIdEmployeeForUdpateView findEmpView = new FindIdEmployeeForUdpateView();
        FindForUdpateEmployeeController findEmpCtrl = new FindForUdpateEmployeeController(findEmpView, eDAO, mainCtx);

        UpdateEmployeeView upEmpView = new UpdateEmployeeView();
        UpdateEmployeeController upEmpCtrl = new UpdateEmployeeController(upEmpView, eDAO, dDAO, deptCtrl);

        // Set vào Main Controller
        mainCtx.setEmployeeModules(empInfoCtrl, empInfoView,
                addEmpCtrl, addEmpView,
                delEmpCtrl, delEmpView,
                findEmpCtrl, findEmpView,
                upEmpCtrl, upEmpView);

        // --- BƯỚC 3: Khởi tạo Department Modules Phức tạp (Cần Employee) ---
        AddDepartmentView addDeptView = new AddDepartmentView();
        AddDepartmentController addDeptCtrl = new AddDepartmentController(addDeptView, dDAO, deptCtrl, addEmpCtrl, upEmpCtrl);

        DeleteDepartmentView delDeptView = new DeleteDepartmentView();
        DeleteDepartmentController delDeptCtrl = new DeleteDepartmentController(delDeptView, dDAO, deptCtrl, eDAO, empInfoCtrl);

        FindForUpdateDepartmentView findDeptView = new FindForUpdateDepartmentView();
        FindForUpdateDepartmentController findDeptCtrl = new FindForUpdateDepartmentController(findDeptView, dDAO, mainCtx);

        UpdateDepartmentView upDeptView = new UpdateDepartmentView();
        UpdateDepartmentController upDeptCtrl = new UpdateDepartmentController(upDeptView, dDAO, deptCtrl);

        // Set vào Main Controller
        mainCtx.setDepartmentAdvancedModules(addDeptCtrl, addDeptView,
                delDeptCtrl, delDeptView,
                findDeptCtrl, findDeptView,
                upDeptCtrl, upDeptView);

        // --- BƯỚC 4: Khởi tạo Room Modules ---
        RoomView roomView = new RoomView();
        RoomController roomCtrl = new RoomController(roomView, rDAO);

        AddRoomView addRoomView = new AddRoomView();
        AddRoomController addRoomCtrl = new AddRoomController(addRoomView, rDAO, roomCtrl);

        FindForUpdateView findRoomView = new FindForUpdateView();
        FindForUpdateRoomController findRoomCtrl = new FindForUpdateRoomController(findRoomView, rDAO, mainCtx);

        UpdateRoomView upRoomView = new UpdateRoomView();
        UpdateRoomController upRoomCtrl = new UpdateRoomController(upRoomView, rDAO, roomCtrl);

        DeleteRoomView delRoomView = new DeleteRoomView();
        DeleteRoomController delRoomCtrl = new DeleteRoomController(delRoomView, rDAO, roomCtrl);

        // Set vào Main Controller
        mainCtx.setRoomModules(roomCtrl, roomView,
                addRoomCtrl, addRoomView,
                findRoomCtrl, findRoomView,
                upRoomCtrl, upRoomView,
                delRoomCtrl, delRoomView);
    }
}
