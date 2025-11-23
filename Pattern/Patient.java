package Java_project.Pattern;

import java.sql.Date; // Cần import kiểu Date cho CSDL

// Class để chứa dữ liệu bệnh nhân
public class Patient {
    private int patientId;
    private String firstName;
    private String lastName;
    private Date dateOfBirth;
    private String gender;
    private String phoneNumber;
    private String room;
    private String address;
    private Date registrationDate;

    // Thêm constructor
    public Patient(int patientId, String firstName, String lastName, Date dateOfBirth, String gender, String phoneNumber, String roomNO, String address, Date registrationDate) {
        this.patientId = patientId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.room = roomNO;
        this.address = address;
        this.registrationDate = registrationDate;
    }

    // Getters
    public int getPatientId() { return patientId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public Date getDateOfBirth() { return dateOfBirth; }
    public String getGender() { return gender; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getRoom() { return room; }
    public String getAddress() { return address; }
    public Date getRegistrationDate() { return registrationDate; }
}