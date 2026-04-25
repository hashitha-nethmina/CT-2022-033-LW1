import javax.swing.*;
import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);

        System.out.println("Enter First Name : ");
        String first = scanner.next();

        System.out.println("Enter Second Name: ");
        String second = scanner.next();

        String fullName = first + "" + second;

        JFrame frame = new JFrame();

        frame.setSize(600,450);
        frame.setTitle((fullName));
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
