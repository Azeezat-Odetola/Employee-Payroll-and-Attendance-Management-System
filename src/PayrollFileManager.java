import java.io.*;

public class PayrollFileManager implements FileHandler {
    private static final String FILE_NAME = "payroll_records.csv";

    @Override
    public void saveData() {

    }

    @Override
    public void loadData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No payroll records found.");
        }
    }

    public void savePayrollRecord(int employeeId, String name, String department, double totalPay, int daysPresent) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(employeeId + "," + name + "," + department + "," + totalPay + "," + daysPresent);
            writer.newLine();
            System.out.println("Payroll record saved for Employee ID: " + employeeId);
        } catch (IOException e) {
            System.out.println("Error saving payroll record: " + e.getMessage());
        }
    }

    public void displayAllPayrollRecords() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No payroll records to display.");
            return;
        }

        System.out.println("\n===== PAYROLL RECORDS =====");
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 5) {
                    System.out.println("ID: " + data[0] +
                            " | Name: " + data[1] +
                            " | Dept: " + data[2] +
                            " | Total Pay: " + data[3] +
                            " | Days Present: " + data[4]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading payroll records: " + e.getMessage());
        }
        System.out.println("===========================\n");
    }

    public void clearAllPayrollRecords() {
        try (PrintWriter writer = new PrintWriter(FILE_NAME)) {
            writer.print("");
            System.out.println("All payroll records cleared.");
        } catch (IOException e) {
            System.out.println("Error clearing payroll records: " + e.getMessage());
        }
    }
}
