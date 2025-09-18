import java.util.Scanner;

class NegativeExptions extends Exception {
    public NegativeExptions(String message) {
        super(message);
    }
}

public class NegativeExp {
    public static void checkValue(int value) throws NegativeExptions {
        if (value < 0) {
            throw new NegativeExptions("Entered value is negative: " + value);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];

        System.out.println("Enter elements for array");
        for (int i = 0; i < arr.length;) {
            try {
                int value = sc.nextInt();
                checkValue(value);
                arr[i] = value;
                i++;
            } catch (NegativeExptions e) {
                System.out.println("Exception message: "+ e.getMessage());
            }
        }

        System.out.println("Elements of array are: ");
        for (int val : arr){
            System.out.print(" "+val);
        }        
        sc.close();
    }
}