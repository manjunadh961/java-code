import java.util.Scanner;
public class userinput{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Entr u r name:");
        String name = sc.nextLine();
        System.out.println("Hello " +name);
        System.out.print("Enter u r age: ");
        int age = sc.nextInt();
        System.out.println("Your age is: "+ age);
               sc.close();
    }
}