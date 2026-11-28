import java.util.ArrayList;
import java.util.Comparator;

class StudentSortable {
    int studentID;
    String studentName;
    String studentRollNo;
    double studentSPI;

    StudentSortable(int studentID, String studentName, String studentRollNo, double studentSPI) {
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

public class P13c6 {
    public static void main(String[] args) {
        ArrayList<StudentSortable> students = new ArrayList<>();
        students.add(new StudentSortable(1, "Rutvi Gautami", "24010101077", 8.64));
        students.add(new StudentSortable(2, "Aarav Patel", "24010101012", 8.15));
        students.add(new StudentSortable(3, "Neha Sharma", "24010101029", 8.92));
        students.add(new StudentSortable(4, "Karan Mehta", "24010101045", 7.88));

        students.sort(Comparator.comparingDouble((StudentSortable s) -> s.studentSPI).reversed());

        System.out.println("Students Sorted by SPI (Descending):");
        for (StudentSortable s : students) {
            System.out.println("  " + s);
        }
    }
}
