import java.util.Scanner;

public class BasicJavaProgramming {
    public static void main(String[] args) {

        Scanner obj = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String Name = obj.nextLine();
        System.out.println("Your name is: " + Name);
       
    }
}
