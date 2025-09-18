import java.util.Scanner;

public class CharacterType {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a character: ");
        String input = sc.nextLine();

        if (input.length() !=1) {
            System.out.println("Enter at least one char");
        }

        char cha = input.charAt(0);

        if (Character.isUpperCase(cha)) {
            System.out.println("Enter value is upper case: "+cha);
        }
        else if (Character.isLowerCase(cha)) {
            System.out.println("Entered value is lowerrcase: "+cha);
        }else if(Character.isDigit(cha)){
            System.out.println("Entered value is a digit. "+cha);
        }else if (Character.isWhitespace(cha)) {
            System.out.println("Enter char is spacebar");
        }
        else{
            System.out.println("Entered value is a specieal char");
        }
        sc.close();
    }
}