public class PartTimeEmployee extends Employee {
    double hourlyRate;
    double hoursWorked;
    double finalPayment;

    PartTimeEmployee(int id, String name, String department, double baseSalary,double hourlyRate, double hoursWorked){
        super(id, name, department, baseSalary);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }


}
