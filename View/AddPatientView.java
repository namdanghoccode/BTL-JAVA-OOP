package Java_project.View;

// THAY ĐỔI: Kế thừa từ BasePatientForm
public class AddPatientView extends BasePatientForm {

    public AddPatientView() {
        // THAY ĐỔI: Truyền vào tiêu đề và tên nút bấm cho form "Add Patient"
        super("Add New Patient", "Save");
    }
}