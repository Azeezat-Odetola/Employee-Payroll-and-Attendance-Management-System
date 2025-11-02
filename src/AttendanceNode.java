class AttendanceNode {


    AttendanceNode next;
    String date;
    int employeeID;
    String status;

    AttendanceNode(int date, String employeeID, String status){
        this.date = String.valueOf(date);
        this.employeeID = Integer.parseInt(employeeID);
        this.status = status;
        this.next = null;
    }

}
