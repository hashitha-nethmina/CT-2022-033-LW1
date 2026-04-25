import java.util.Scanner;

public class Q10 {
    static void main(){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter word: ");
        String word = scanner.nextLine();

        int middle = word.length() / 2;

        System.out.println(word.charAt(middle));
    }
}
