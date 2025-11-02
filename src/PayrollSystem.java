import java.util.Scanner;

public class PayrollSystem {

    // 🎨 ANSI color codes
    public static final String RESET = "\u001B[0m";
    public static final String CYAN = "\u001B[36m";
    public static final String YELLOW = "\u001B[33m";
    public static final String GREEN = "\u001B[32m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String RED = "\u001B[31m";
    public static final String BOLD = "\u001B[1m";

    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        EmployeeList employeeList = new EmployeeList();
        AttendanceList attendanceList = new AttendanceList();
        PayrollFileManager payrollFileManager = new PayrollFileManager();
        AttendanceFileManager attendanceFileManager = new AttendanceFileManager(attendanceList);

        // Load saved data
        attendanceFileManager.loadData();
        payrollFileManager.loadData();

        // Fancy welcome
        showWelcomeAnimation();

        // Main program loop
        while (true) {
            clearScreen();
            printHeader("EMPLOYEE PAYROLL & ATTENDANCE SYSTEM");

            System.out.println(BLUE + "╔══════════════════════════════════════════════╗" + RESET);
            System.out.println(BLUE + "║" + YELLOW + " 1. Add Employee                              " + BLUE + "║" + RESET);
            System.out.println(BLUE + "║" + YELLOW + " 2. Edit Employee                             " + BLUE + "║" + RESET);
            System.out.println(BLUE + "║" + YELLOW + " 3. Delete Employee                           " + BLUE + "║" + RESET);
            System.out.println(BLUE + "║" + YELLOW + " 4. Search Employee                           " + BLUE + "║" + RESET);
            System.out.println(BLUE + "║" + YELLOW + " 5. Display All Employees                     " + BLUE + "║" + RESET);
            System.out.println(BLUE + "║" + YELLOW + " 6. Log Attendance                            " + BLUE + "║" + RESET);
            System.out.println(BLUE + "║" + YELLOW + " 7. View Attendance Records                   " + BLUE + "║" + RESET);
            System.out.println(BLUE + "║" + YELLOW + " 8. View Payroll Records                      " + BLUE + "║" + RESET);
            System.out.println(BLUE + "║" + RED + " 9. Save & Exit                               " + BLUE + "║" + RESET);
            System.out.println(BLUE + "╚══════════════════════════════════════════════╝" + RESET);

            System.out.print(PURPLE + "\nEnter your choice: " + RESET);
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": addEmployee(scanner, employeeList); break;
                case "2": editEmployee(scanner, employeeList); break;
                case "3": deleteEmployee(scanner, employeeList); break;
                case "4": searchEmployee(scanner, employeeList); break;
                case "5": employeeList.forwardTraversal(); pause(); break;
                case "6": attendanceList.logAttendance(scanner, employeeList); pause(); break;
                case "7": attendanceList.displayAll(); pause(); break;
                case "8": payrollFileManager.displayAllPayrollRecords(); pause(); break;
                case "9":
                    System.out.println(GREEN + "\n💾 Saving all data..." + RESET);
                    Thread.sleep(800);
                    attendanceFileManager.saveData();
                    System.out.println(GREEN + "✅ Data saved successfully. Goodbye!" + RESET);
                    Thread.sleep(1000);
                    System.exit(0);
                    break;
                default:
                    System.out.println(RED + "❌ Invalid choice. Please try again." + RESET);
                    pause();
            }
        }
    }

    // 🎬 Animated welcome intro
    private static void showWelcomeAnimation() throws InterruptedException {
        clearScreen();
        String[] lines = {
                CYAN + "╔════════════════════════════════════════════════════════╗",
                CYAN + "║" + RESET + BOLD + "        WELCOME TO EMPLOYEE PAYROLL SYSTEM         " + CYAN + "║",
                CYAN + "║" + RESET + "          Created by ULTIMATE DEV.AZEEZAT ❤️        " + CYAN + "║",
                CYAN + "╚════════════════════════════════════════════════════════╝" + RESET
        };

        for (String line : lines) {
            System.out.println(line);
            Thread.sleep(300);
        }

        System.out.print(YELLOW + "\nLoading modules" + RESET);
        for (int i = 0; i < 5; i++) {
            System.out.print(".");
            Thread.sleep(400);
        }

        System.out.println(GREEN + "\nSystem ready! Press Enter to continue..." + RESET);
        new Scanner(System.in).nextLine();
    }

    // 🎨 Header design
    private static void printHeader(String title) {
        System.out.println(BLUE + "╔════════════════════════════════════════════════════════╗" + RESET);
        System.out.println(BLUE + "║" + CYAN + BOLD + "              " + title + "              " + RESET + BLUE + "║");
        System.out.println(BLUE + "╚════════════════════════════════════════════════════════╝" + RESET);
    }

    // 🧹 Clear console screen
    private static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    // ⏸ Pause after actions
    private static void pause() {
        System.out.print(YELLOW + "\nPress Enter to continue..." + RESET);
        new Scanner(System.in).nextLine();
    }

    // 🧾 Add employee
    private static void addEmployee(Scanner scanner, EmployeeList employeeList) {
        try {
            System.out.print(CYAN + "Enter Employee ID: " + RESET);
            long id = Long.parseLong(scanner.nextLine().trim());
            if (employeeList.searchEmployee(id) != null) {
                System.out.println(RED + "Employee ID already exists!" + RESET);
                return;
            }

            System.out.print(CYAN + "Enter Employee Name: " + RESET);
            String name = scanner.nextLine().trim();
            System.out.print(CYAN + "Enter Department: " + RESET);
            String dept = scanner.nextLine().trim();

            System.out.println(YELLOW + "\nWhere to add this employee?" + RESET);
            System.out.println("1. Beginning of list");
            System.out.println("2. End of list");
            String pos = scanner.nextLine().trim();

            if (pos.equals("1"))
                employeeList.addEmployeeToTheBeginningOfTheList(id, name, dept);
            else
                employeeList.addEmployeeToTheEndOfTheList((int) id, name, dept);

            System.out.println(GREEN + "✅ Employee added successfully!" + RESET);
            pause();

        } catch (NumberFormatException e) {
            System.out.println(RED + "Invalid input! ID must be a number." + RESET);
            pause();
        }
    }

    // ✏️ Edit employee
    private static void editEmployee(Scanner scanner, EmployeeList employeeList) {
        try {
            System.out.print(CYAN + "Enter Employee ID to edit: " + RESET);
            long id = Long.parseLong(scanner.nextLine().trim());
            System.out.print(CYAN + "Enter new Name: " + RESET);
            String name = scanner.nextLine().trim();
            System.out.print(CYAN + "Enter new Department: " + RESET);
            String dept = scanner.nextLine().trim();
            employeeList.editEmployee((int) id, name, dept);
            pause();
        } catch (NumberFormatException e) {
            System.out.println(RED + "Invalid ID format." + RESET);
            pause();
        }
    }

    // 🗑️ Delete employee
    private static void deleteEmployee(Scanner scanner, EmployeeList employeeList) {
        try {
            System.out.print(CYAN + "Enter Employee ID to delete: " + RESET);
            long id = Long.parseLong(scanner.nextLine().trim());
            employeeList.deleteEmployee((int) id);
            pause();
        } catch (NumberFormatException e) {
            System.out.println(RED + "Invalid ID format." + RESET);
            pause();
        }
    }

    // 🔍 Search employee
    private static void searchEmployee(Scanner scanner, EmployeeList employeeList) {
        try {
            System.out.print(CYAN + "Enter Employee ID to search: " + RESET);
            long id = Long.parseLong(scanner.nextLine().trim());
            EmployeeNode found = employeeList.searchEmployee(id);
            if (found != null) {
                System.out.println(GREEN + "\nEmployee Found:" + RESET);
                System.out.println("ID: " + found.id + " | Name: " + found.name + " | Dept: " + found.department);
            } else {
                System.out.println(RED + "Employee not found." + RESET);
            }
            pause();
        } catch (NumberFormatException e) {
            System.out.println(RED + "Invalid ID format." + RESET);
            pause();
        }
    }
}
