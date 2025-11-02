public class EmployeeNode {

    //Doubly Linked List.

    EmployeeNode prev, next;
    long id;
    String name;
    String department;



    public EmployeeNode(int id, String name, String department){
        this.id = id;
        this.name = name;
        this.department = department;
        this.next = null;
        this.prev = null;

}
}
