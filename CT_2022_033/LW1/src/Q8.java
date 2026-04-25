import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a sentence with '!': ");
        String input = scanner.nextLine();

        int index = input.indexOf('!');

        String part1 = input.substring(0,index);
        String part2 = input.substring(index+1);

        System.out.println(part1.trim());
        System.out.println(part2.trim());
    }
}
