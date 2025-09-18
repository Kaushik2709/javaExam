// import java.util.Scanner;
// import java.util.InputMismatchException;

// public class devide {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
        
//         try {
//             System.out.println("Enter numerator");
//             int numerator = sc.nextInt();

//             System.out.println("Enter denominator");
//             int denominator = sc.nextInt();

//             int result = numerator / denominator;
//             System.out.println("Result: "+result);
//         } catch (ArithmeticException e) {
//             System.out.println("Division by 0 is not possible");
//         }catch(InputMismatchException e){
//             System.out.println("Invalid input");
//         }finally{
//             System.out.println("Program finished");
//         }
//     }   
// }
import java.util.Scanner;
class DevideExceptions extends Exception{
	public DevideExceptions(String message){
		super(message);
	}
}

class Devide{
	public static void main(String[] args){
		int numerator;
		int denominator;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter numerator");
		numerator = sc.nextInt();
		
		System.out.println("Enter denominator");
		denominator = sc.nextInt();
		try{
			if(denominator == 0){
			throw new DevideExceptions("Divison is not possible");
		}
			int result = numerator/denominator;
		
		System.out.println("Result of devide is"+result);
		}catch(DevideExceptions e){
			System.out.println("Error is: "+ e.getMessage());
		}
		
		
		
		
	}
}