public class FullTimeEmployee extends Employee{
    int bonus;
    double finalPayment;
    public FullTimeEmployee(int id, String name, String department, double baseSalary,int bonus){
        super(id, name, department, baseSalary);
        this.bonus = bonus;
    }


}
