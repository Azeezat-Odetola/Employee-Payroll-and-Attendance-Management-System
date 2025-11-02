import java.util.Scanner;

public class AttendanceList {
    AttendanceNode head;

    AttendanceList(){
        head = null;
    }

    public void addAttendance(String date, int employeeID, String status){
        AttendanceNode newAttendance = new AttendanceNode( employeeID, date,status);

        if(head == null){
            head = newAttendance;
            return;
        }
        AttendanceNode current = head;
        while (current.next != null){
            current = current.next;
        }
        current.next = newAttendance;

    }

void logAttendance(Scanner scanner, EmployeeList employeeList){
        int id;
    System.out.println("Enter Employee ID: ");

    try {
        id = Integer.parseInt(scanner.nextLine().trim());
    }
    catch(NumberFormatException exception){
        System.out.println("Invalid ID!, please enter a number.");
        return;
    }

    System.out.println("Enter status (Present/Absent): ");
    String status = scanner.nextLine().trim();
    if(status.isEmpty()){
        System.out.println("status cannot be empty! ");
        return;
    }

    System.out.println("Enter Date (DD-MM-YYYY): ");
    String date = scanner.nextLine().trim();

    EmployeeNode employee = employeeList.searchEmployee(id);
    if (employee == null) {
        System.out.println("Error: Employee ID not found!");
        return;
    }

   addAttendance(date, id, status);
    System.out.println("Attendance added successfully for " + employee.name);

}


    public void displayAll(){

        if(head == null){
            System.out.println("No attendance records found. ");
            return;
        }

        AttendanceNode current = head;
        while (current!= null){
            System.out.println("ID: " + current.employeeID +  " | Date: " + current.date + " | Status: " + current.status);
        current = current.next;
        }
    }


}
