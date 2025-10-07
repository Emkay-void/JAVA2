import java.util.Scanner;

public class MarksSheet {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Input student details
        System.out.println("=== STUDENT MARK SHEET ===");
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Roll Number: ");
        int rollNo = scanner.nextInt();
        
        // Input marks for 5 subjects
        System.out.print("Enter Marks for English (out of 100): ");
        int Eng = scanner.nextInt();
        
        System.out.print("Enter Marks for OOPs (out of 100): ");
        int OOPs = scanner.nextInt();
        
        System.out.print("Enter Marks for DLD (out of 100): ");
        int DLD = scanner.nextInt();
        
        System.out.print("Enter Marks for DS (out of 100): ");
        int DS = scanner.nextInt();
        
        System.out.print("Enter Marks for IS (out of 100): ");
        int IS = scanner.nextInt();

        System.out.print("Enter Marks for ICP (out of 100): ");
        int ICP = scanner.nextInt();
        
        scanner.close();
        
        // Calculate total marks and percentage
        int totalMarks = Eng + OOPs + DLD + DS + IS + ICP;
        double percentage = (totalMarks / 600.0) * 100;
        
        // Determining grade using if-else 
        String grade;
        if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 80) {
            grade = "A";
        } else if (percentage >= 70) {
            grade = "B+";
        } else if (percentage >= 60) {
            grade = "B";
        } else if (percentage >= 50) {
            grade = "C";
        } else if (percentage >= 40) {
            grade = "D";
        } else {
            grade = "F";
        }
        
        // Displaying the mark sheet
        System.out.println("\n=== MARK SHEET ===");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("English : " + Eng);
        System.out.println("OOPs: " + OOPs);
        System.out.println("DLD: " + DLD);
        System.out.println("DS: " + DS);
        System.out.println("IS: " + IS);
        System.out.println("ICP: " + ICP);
        System.out.println("Total Marks: " + totalMarks + "/600");
        System.out.println("Percentage: " + String.format("%.2f", percentage) + "%");
        System.out.println("Grade: " + grade);
        
        // Checking if student passed or failed
        if (percentage >= 40) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }
    }
}