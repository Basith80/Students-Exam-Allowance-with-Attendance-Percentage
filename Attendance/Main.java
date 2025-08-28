package Projects.Attendance;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=====================================================");
        System.out.println("            STUDENTS ATTENDANCE MANAGEMENT ");
        System.out.println("=====================================================");
        System.out.print("How many students are in the class: ");
        int count = scanner.nextInt();
        System.out.print("No.of Working days: ");
        int days = scanner.nextInt();

        String[] stdNames = new String[count];
        int[] stdRegs = new int[count];

        for (int i = 0; i < count; i++) {
            System.out.println("-----------------------------------------------------");
            System.out.print("Enter Student " + (i + 1) + " Name: ");
            stdNames[i] = scanner.next();
            System.out.print("Enter Student " + (i + 1) + " Reg no: ");
            stdRegs[i] = scanner.nextInt();
        }
        System.out.println("---------------------------------------------------------");

        System.out.print("Students Name: ");
        for (String name : stdNames) {
            System.out.print(name + " ");
        }
        System.out.println();
        System.out.print("Students Register no: ");
        for (int reg : stdRegs) {
            System.out.print(reg + " ");
        }
        System.out.println();
        System.out.println("--------------------------------------------------------");

        int[] attendance = enterAttendance(stdRegs, days);
        System.out.println(Arrays.toString(attendance));


        System.out.println();
        System.out.print("Enter minimum attendance needed: ");
        double minPercentage = scanner.nextDouble();
        double[] attendancePercentage = calculatePercentage(attendance, minPercentage, days);
        System.out.println(Arrays.toString(attendancePercentage));

        System.out.println();
        System.out.println("=====================================================");
        System.out.println("        Students final Attendance Percentage");
        System.out.println("=====================================================");

        for (int i = 0; i < stdNames.length; i++) {
            System.out.println("Student " + stdNames[i] + " of register number " + stdRegs[i] + " have " + attendancePercentage[i] + "% of Attendance");
        }

        for (int i = 0; i < attendancePercentage.length; i++) {
            if (attendancePercentage[i] < minPercentage) {
                System.out.println(stdNames[i] + " not eligible for exam because (He/She) only got " + attendancePercentage[i] + "% of Attendance");
            }
        }

    }

    private static double[] calculatePercentage(int[] attendance, double minPercentage, int days) {
        double[] attendancePercentage = new double[attendance.length];

        for (int i = 0; i < attendance.length; i++) {
            attendancePercentage[i] = (double) ( (double)attendance[i] / (double) days) * (100);
        }
        return attendancePercentage;
    }

    private static int[] enterAttendance(int[] stdReg, int days) {

        Scanner scanner = new Scanner(System.in);

        int[] attendance = new int[stdReg.length];

        //Adding full days
        for (int j = 0; j < stdReg.length; j++) {
            attendance[j] = days;
        }

        System.out.println(Arrays.toString(attendance));
        for (int i = 1; i <= days; i++) {
            System.out.print("DAY " + i + " ");


            System.out.print("How many students are absent today: ");
            int absentCount = scanner.nextInt();


            for (int j = 1; j <= absentCount; j++) {
                System.out.println("Enter the Absentees " + i + " Register Number");
                int absentReg = scanner.nextInt();
                for (int k = 0; k < attendance.length; k++) {
                    if (stdReg[k] == absentReg) {
                        attendance[k] --;
                    }
                }
            }



        }


        return attendance;
    }
}