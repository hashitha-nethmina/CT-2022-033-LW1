import java.util.Scanner;

public class Q11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Enter First Name : ");
        String first = scanner.next();

        System.out.println(" Enter Middle Name : ");
        String middle = scanner.next();

        System.out.println(" Enter Last Name : ");
        String last = scanner.next();

        char middleInitial= middle.charAt(0);

        System.out.println(last+ ","+ first + " " + middleInitial+".");
    }
}
