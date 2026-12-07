import java.util.Scanner;
public class MLG{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String Adjetive;
        String Noun;
        String Verb;
        System.out.print("Enter an Adjective: ");
        Adjetive = sc.nextLine();
        System.out.print("ENter a Noun: ");
        Noun = sc.nextLine();
        System.out.print("Enter a Verb ");
        Verb = sc.nextLine();
        System.out.println("Today iam " + Adjetive + " Every Where");
        System.out.println("In clg " + Noun + " good boy");
        System.out.println("iam "+ Verb);
        sc.close();


    }
}