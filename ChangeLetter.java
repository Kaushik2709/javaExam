import java.util.Scanner;

public class ChangeLetter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        
        for (int i = 0; i < input.toCharArray().length; i++) {
            char ch = input.charAt(i);
            char Upper = Character.toUpperCase(ch);
            System.out.print(Upper);
        }
    }
}
