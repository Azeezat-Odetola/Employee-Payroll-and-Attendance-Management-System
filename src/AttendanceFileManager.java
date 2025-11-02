import java.io.*;

public class AttendanceFileManager {
    AttendanceList attendanceList;
    public AttendanceFileManager(AttendanceList attendanceList){
        this.attendanceList = attendanceList;
    }

    File file = new File("attendance.csv");

    void saveData(){
        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file))){
            AttendanceNode current = attendanceList.head;

            while (current != null){
                bufferedWriter.write(current.date + ", " + current.employeeID + ", " + current.status);
                bufferedWriter.newLine();
                current = current.next;
            }
            System.out.println("Attendance data saved successfully!");



        }catch(IOException ioException){
            System.out.println("Error while saving to file: "+ ioException.getMessage());

        }
    } void loadData(){

        if(!file.exists()){
            return;
        }

        try(BufferedReader bufferedReader = new BufferedReader(new FileReader(file))){
            String line;
            while((line = bufferedReader.readLine())!= null){
                String [] parts = line.split(", ");

                if (parts.length < 3){
                    continue;
                }

                String date = parts[0];
                int employeeID = Integer.parseInt(parts[1]);
                String status = parts[2];
                attendanceList.addAttendance(date, employeeID, status);

            }
            System.out.println("Attendance data loaded successfully!");

        }
        catch(IOException ioException){
            System.out.println("Error while loading from file: "+ ioException.getMessage());

        }


    }
}
