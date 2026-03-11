import java.util.Scanner;

public class handshake {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numberOfStudents;
        int handshakes;

        // Taking input
        System.out.print("Enter number of students: ");
        numberOfStudents = sc.nextInt();

        // Formula for maximum handshakes
        handshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;

        // Output
        System.out.println("The number of possible handshakes is " + handshakes);
    }
}