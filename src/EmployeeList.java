public class EmployeeList {
    static EmployeeNode head;
    EmployeeNode tail;

    EmployeeList() {
        head = null;
        tail = null;
    }

    public void addEmployeeToTheBeginningOfTheList(long id, String name, String department) {
        if (searchEmployee(id) != null) {
            System.out.println("Error: Employee already exists!");
            return;
        }

        EmployeeNode newNode = new EmployeeNode((int) id, name, department);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        System.out.println("Employee added successfully!");
    }

    public void addEmployeeToTheEndOfTheList(int id, String name, String department) {
        if (searchEmployee(id) != null) {
            System.out.println("Error: Employee already exists!");
            return;
        }

        EmployeeNode newNode = new EmployeeNode(id, name, department);
        if (tail != null) {
            newNode.prev = tail;
            tail.next = newNode;
        } else {
            head = newNode;
        }
        tail = newNode;
        System.out.println("Employee added successfully!");
    }

    public void deleteEmployee(int id) {
        if (head == null) {
            System.out.println("No employees to delete.");
            return;
        }

        EmployeeNode current = head;
        while (current != null) {
            if (current.id == id) {
                if (current == head && current == tail) {
                    head = tail = null;
                } else if (current == head) {
                    head = head.next;
                    head.prev = null;
                } else if (current == tail) {
                    tail = tail.prev;
                    tail.next = null;
                } else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                }

                System.out.println("Employee with ID " + id + " deleted successfully!");
                return;
            }
            current = current.next;
        }
        System.out.println("Employee with ID " + id + " not found.");
    }

    public void forwardTraversal() {
        if (head == null) {
            System.out.println("The list is empty.");
            return;
        }

        EmployeeNode current = head;
        while (current != null) {
            System.out.println(current.id + " " + current.name + " " + current.department);
            current = current.next;
        }
    }

    public EmployeeNode searchEmployee(long id) {
        EmployeeNode current = head;
        while (current != null) {
            if (current.id == id) return current;
            current = current.next;
        }
        return null;
    }

    public void editEmployee(int id, String newName, String newDepartment) {
        EmployeeNode employee = searchEmployee(id);
        if (employee != null) {
            employee.name = newName;
            employee.department = newDepartment;
            System.out.println("Employee updated successfully!");
        } else {
            System.out.println("Employee not found!");
        }
    }
}
