import java.util.ArrayList;

class StudentEntity {
    int studentID;
    String studentName;
    String studentRollNo;
    double studentSPI;

    StudentEntity(int studentID, String studentName, String studentRollNo, double studentSPI) {
        this.studentID = studentID;
        this.studentName = studentName;
        this.studentRollNo = studentRollNo;
        this.studentSPI = studentSPI;
    }

    @Override
    public String toString() {
        return "StudentID=" + studentID + ", Name=" + studentName + ", RollNo=" + studentRollNo + ", SPI=" + studentSPI;
    }
}

public class P13c5 {
    public static void main(String[] args) {
        ArrayList<StudentEntity> students = new ArrayList<>();
        students.add(new StudentEntity(1, "Rutvi Gautami", "24010101077", 8.64));
        students.add(new StudentEntity(2, "Aarav Patel", "24010101012", 8.15));
        students.add(new StudentEntity(3, "Neha Sharma", "24010101029", 8.92));

        System.out.println("Student List:");
        for (StudentEntity s : students) {
            System.out.println("  " + s);
        }
    }
}
