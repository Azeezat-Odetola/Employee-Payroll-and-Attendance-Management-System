import java.util.Scanner;

public class ExceptionManagement {
    Scanner scanner = new Scanner(System.in);
    EmployeeList employeeList;
   AttendanceList attendanceList;
   PayrollFileManager payrollFileManager;
   AttendanceFileManager attendanceFileManager;


   public ExceptionManagement(EmployeeList employeeList,AttendanceList attendanceList,
    PayrollFileManager payrollFileManager, AttendanceFileManager attendanceFileManager){

   this.employeeList = employeeList;
   this.attendanceList = attendanceList;
   this.payrollFileManager = payrollFileManager;
   this.attendanceFileManager = attendanceFileManager;

   }

    void handleEmployeeInput(){
 try{
     System.out.println("Enter Employee ID: ");
        int id = Integer.parseInt(scanner.nextLine().trim());


        System.out.println("Enter Employee's name: ");
        String name = scanner.nextLine().trim();

        if(name.isEmpty()){
            throw new IllegalArgumentException("Name cannot be empty!");
        }

        System.out.println("Enter Employee's department: ");
        String department = scanner.nextLine().trim();
        if (department.isEmpty()){
            throw new IllegalArgumentException("Department's name can't be empty!");
        }

     if (employeeList.searchEmployee(id) != null) {
         System.out.println("Error: Employee ID already exists!");
         return;
     }
     if (employeeList.head == null) {
         System.out.println("No employee records available yet.");
         return;
     }

     if (attendanceList.head == null) {
         System.out.println("No attendance logs found.");
         return;
     }


 }catch(NumberFormatException numberFormatException){
     System.out.println("Invalid input! \nID must only be a number.");


    }catch (IllegalArgumentException e){
     System.out.println(e.getMessage());
 }


 }

}
