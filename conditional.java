import java.util.Scanner;
public class conditional {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name;
        int age;
        System.out.print("Enter u r name: ");
        name =sc.nextLine();
        System.out.print("Enter u r age: ");
        age =sc.nextInt();
        if(name.isEmpty()){
            System.out.println("u r didn't enter any name:");}
        else{
            System.out.println("u r name is: " +name);
        }
        if(age>=20){
            System.out.println("u r eligible to vote");
        }
        else{
            System.out.println("not eligibe to vote");
        }
        sc.close();

    }
    
}
