package day12;

class Enrollment {

    String enrollmentId;
    String learnerName;
    String courseName;
    double fee;
    String paymentStatus;

    // Complete Constructor
    Enrollment(String enrollmentId, String learnerName,
               String courseName, double fee,
               String paymentStatus) {

        this.enrollmentId = enrollmentId;
        this.learnerName = learnerName;
        this.courseName = courseName;
        this.fee = fee;
        this.paymentStatus = paymentStatus;
    }

    // Constructor Chaining
    Enrollment(String enrollmentId, String learnerName,
               String courseName, double fee) {

        this(enrollmentId, learnerName, courseName, fee, "Pending");
    }

    void display() {

        System.out.println("ID: " + enrollmentId);
        System.out.println("Learner: " + learnerName);
        System.out.println("Course: " + courseName);
        System.out.printf("Fee: Rs. %.2f%n", fee);
        System.out.println("Payment Status: " + paymentStatus);
        System.out.println();
    }
}

public class CourseEnrollmentRecord {

    public static void main(String[] args) {

        Enrollment e1 = new Enrollment(
                "E101",
                "Aman",
                "Java Programming",
                12000);

        Enrollment e2 = new Enrollment(
                "E102",
                "Riya",
                "Python",
                15000,
                "Paid");

        System.out.println("ENROLLMENT RECORD 1");
        e1.display();

        System.out.println("ENROLLMENT RECORD 2");
        e2.display();
    }
}