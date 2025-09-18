import java.io.*;
import java.util.Scanner;

public class FileWriting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String filename = "Example.txt";

        try {
            System.out.println("Enter content to file: ");
            String content = sc.nextLine();

            FileWriter writer = new FileWriter(filename);
            writer.write(content);
            writer.close();

            System.out.println("Data added successfully");

            FileReader reader = new FileReader(filename);
            BufferedReader br = new BufferedReader(reader);

            String line;
            if ((line = br.readLine())!=null) {
                System.out.println(line);
            }
            reader.close();
            br.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Error is "+e.getMessage());
        }
    }
}
