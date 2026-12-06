import java.util.Scanner;
public class scp{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String item;
        double price;
        int quantity;
        char currency ='$';
        double total;
        System.out.print("which item would u like to buy: ");
        item = sc.nextLine();
        System.out.print("what is the price of each item ");
        price = sc.nextDouble();
        System.out.print("How many items did u buy ");
        quantity = sc.nextInt();
        total = price*quantity;
        System.out.println("\n u have bought:" + quantity + item);
        System.out.println("Total price: " + currency + total);
        sc.close();
    }
}