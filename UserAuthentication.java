import java.util.Scanner;

class Authentication extends Exception {
    public Authentication(String message) {
        super(message);
    }
}

public class UserAuthentication {
    static String correctUser = "Kaushik";
    static String correctPassword = "1234";

    public static void CheckAuth(String val, String num) throws Authentication {
        if (val == null || val.isEmpty() || num == null || num.isEmpty()) {
            throw new NullPointerException("Enter username and password");
        }
        if (!val.equals(correctUser) || !num.equals(correctPassword)) {
            throw new Authentication("Error username and password");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter userName: ");
            String username = sc.nextLine();
            System.out.println("Enter password");
            String password = sc.nextLine();
            CheckAuth(username,password);
            System.out.println("Login done");
        } catch (NullPointerException e) {
            System.out.println("message: "+e.getMessage());
        }catch(Authentication e){
            System.out.println("Auth message: "+e.getMessage());
        }
        finally{
            sc.close();
        }

    }
}