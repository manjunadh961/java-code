import java.util.Random;
public class rdm {
    public static void main(String[] args) {
        Random rd = new Random();
        int number;
        number = rd.nextInt(1,2);
        System.out.println(number);
        double number2;
        number2 = rd.nextDouble(1,2);
        System.out.println(number2);
    }
}
