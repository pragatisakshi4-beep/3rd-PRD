  import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        do {
            // Student Details
            System.out.print("Student ID                 : ");
            String id = sc.nextLine();

            System.out.print("Student Name               : ");
            String name = sc.nextLine();

            int age;
            do {
                System.out.print("Age                        : ");
                age = sc.nextInt();

                if (age < 15 || age > 35)
                    System.out.println("Invalid age!");

            } while (age < 15 || age > 35);

            sc.nextLine();

            System.out.print("Email                      : ");
            String email = sc.nextLine();

            // Course
            System.out.println("\n1. B.E/B.Tech");
            System.out.println("2. BCA");
            System.out.println("3. MCA");

            int choice;
            String course = "";
            double fee = 0;

            do {
                System.out.print("Course Choice              : ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        course = "B.E/B.Tech";
                        fee = 50000;
                        break;

                    case 2:
                        course = "BCA";
                        fee = 40000;
                        break;

                    case 3:
                        course = "MCA";
                        fee = 45000;
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice < 1 || choice > 3);

            int semester;

            do {
                System.out.print("Semester                   : ");
                semester = sc.nextInt();
            } while (semester < 1 || semester > 8);

            sc.nextLine();

            System.out.print("Career Goal                : ");
            String goal = sc.nextLine();

            // Academic Marks
            System.out.print("Java Marks                 : ");
            double java = sc.nextDouble();

            System.out.print("SQL Marks                  : ");
            double sql = sc.nextDouble();

            System.out.print("Web Technology Marks       : ");
            double web = sc.nextDouble();

            System.out.print("Aptitude Marks             : ");
            double aptitude = sc.nextDouble();

            System.out.print("Communication Marks        : ");
            double communication = sc.nextDouble();

            double total = java + sql + web + aptitude + communication;

            double percentage = ((double) total / 500) * 100;

            String academicResult =
                    (java >= 40 && sql >= 40 && web >= 40 &&
                     aptitude >= 40 && communication >= 40)
                    ? "PASSED" : "FAILED";

            String grade;

            if (percentage >= 90)
                grade = "A+";
            else if (percentage >= 80)
                grade = "A";
            else if (percentage >= 70)
                grade = "B";
            else if (percentage >= 60)
                grade = "C";
            else if (percentage >= 50)
                grade = "D";
            else
                grade = "F";

            // Attendance
            System.out.print("Classes Conducted          : ");
            int conducted = sc.nextInt();

            System.out.print("Classes Attended           : ");
            int attended = sc.nextInt();

            double attendance =
                    ((double) attended / conducted) * 100;

            String attendanceStatus =
                    attendance >= 75 ? "REGULAR" : "SHORTAGE";

            // Assignments
            System.out.print("Number of Assignments      : ");
            int n = sc.nextInt();

            int assignmentTotal = 0;
            int validAssignments = 0;

            for (int i = 1; i <= n; i++) {

                System.out.print("Assignment " + i + " Score (-1 to stop): ");
                int score = sc.nextInt();

                if (score == -1) {
                    System.out.println("Assignment entry stopped.");
                    break;
                }

                if (score < 0 || score > 10) {
                    System.out.println("Invalid score - skipped.");
                    continue;
                }

                assignmentTotal += score;
                validAssignments++;
            }

            double assignmentAverage =
                    validAssignments > 0
                    ? (double) assignmentTotal / validAssignments
                    : 0;

            String assignmentStatus =
                    assignmentAverage >= 5
                    ? "SATISFACTORY"
                    : "UNSATISFACTORY";

            // Scholarship
            double scholarshipPercentage;

            if (percentage >= 90)
                scholarshipPercentage = 10;
            else if (percentage >= 80)
                scholarshipPercentage = 5;
            else
                scholarshipPercentage = 0;

            double scholarshipAmount =
                    fee * scholarshipPercentage / 100;

            double payable =
                    fee - scholarshipAmount;

            // Fee
            System.out.print("Amount Paid                : ");
            double paid = sc.nextDouble();

            double balance = payable - paid;

            String feeStatus =
                    balance <= 0 ? "PAID" : "PENDING";

            // Final Clearance
            boolean cleared =
                    academicResult.equals("PASSED") &&
                    attendance >= 75 &&
                    assignmentStatus.equals("SATISFACTORY") &&
                    balance <= 0;

            String finalStatus =
                    cleared
                    ? "CLEARED FOR NEXT SEMESTER"
                    : "NOT CLEARED";

            // Failed Conditions
            String failed = "";

            if (!academicResult.equals("PASSED"))
                failed += "- Academic criteria failed.\n";

            if (attendance < 75)
                failed += "- Attendance is below 75%.\n";

            if (!assignmentStatus.equals("SATISFACTORY"))
                failed += "- Assignment performance is low.\n";

            if (balance > 0)
                failed += "- Fee payment is pending.\n";

            if (failed.equals(""))
                failed = "None";

            // Recommendation
            String recommendation;

            if (cleared) {
                recommendation =
                        "Maintain the current performance in the next semester.";
            } else {
                recommendation =
                        "Improve the failed areas before the next semester.";
            }

            // Final Report
            System.out.println("\n========================================================");
            System.out.println("                 STUDENT SEMESTER REPORT");
            System.out.println("========================================================");

            System.out.println("Student ID                 : " + id);
            System.out.println("Student Name               : " + name);
            System.out.println("Age                        : " + age);
            System.out.println("Email                      : " + email);
            System.out.println("Course                     : " + course);
            System.out.println("Semester                   : " + semester);
            System.out.println("Career Goal                : " + goal);

            System.out.println("\n---------------- ACADEMIC SUMMARY --------------------");
            System.out.println("Java Marks                 : " + java);
            System.out.println("SQL Marks                  : " + sql);
            System.out.println("Web Technology Marks       : " + web);
            System.out.println("Aptitude Marks             : " + aptitude);
            System.out.println("Communication Marks        : " + communication);
            System.out.println("Total Marks                : " + (int) total + "/500");
            System.out.printf("Percentage                 : %.2f%%%n", percentage);
            System.out.println("Academic Result            : " + academicResult);
            System.out.println("Grade                      : " + grade);

            System.out.println("\n---------------- ATTENDANCE SUMMARY ------------------");
            System.out.println("Classes Conducted          : " + conducted);
            System.out.println("Classes Attended           : " + attended);
            System.out.printf("Attendance Percentage      : %.2f%%%n", attendance);
            System.out.println("Attendance Status          : " + attendanceStatus);

            System.out.println("\n---------------- ASSIGNMENT SUMMARY ------------------");
            System.out.println("Valid Assignments          : " + validAssignments);
            System.out.println("Assignment Total           : " + assignmentTotal);
            System.out.printf("Assignment Average         : %.2f%n", assignmentAverage);
            System.out.println("Assignment Status          : " + assignmentStatus);

            System.out.println("\n---------------- FEE SUMMARY -------------------------");
            System.out.printf("Base Semester Fee          : ₹%.2f%n", fee);
            System.out.printf("Scholarship Percentage     : %.0f%%%n",
                    scholarshipPercentage);
            System.out.printf("Scholarship Amount         : ₹%.2f%n",
                    scholarshipAmount);
            System.out.printf("Final Payable Fee          : ₹%.2f%n",
                    payable);
            System.out.printf("Amount Paid                : ₹%.2f%n", paid);
            System.out.printf("Fee Balance                : ₹%.2f%n", balance);
            System.out.println("Fee Status                 : " + feeStatus);

            System.out.println("\n---------------- FINAL STATUS ------------------------");
            System.out.println("Semester Clearance         : " + finalStatus);

            System.out.println("\n---------------- FAILED CONDITIONS -------------------");
            System.out.println(failed);

            System.out.println("\n---------------- RECOMMENDATIONS ---------------------");
            System.out.println(recommendation);

            System.out.println("========================================================");

            System.out.print("\nProcess another student? (1=Yes, 0=No): ");
            int again = sc.nextInt();
            sc.nextLine();

            if (again == 0)
                break;

        } while (true);

        System.out.println("\nThank you for using CampusTrack!");

        sc.close();
    }
}

