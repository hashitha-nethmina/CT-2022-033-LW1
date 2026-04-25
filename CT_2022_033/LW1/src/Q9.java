import java.util.Scanner;

public class Q9 {
    static void main(){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter text: ");
        String word = scanner.nextLine();

        System.out.println(word.length());
        System.out.println(word.charAt(0));
        System.out.println(word.charAt(word.length() - 1));
    }
}