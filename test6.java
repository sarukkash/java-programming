import java.util.Scanner;
public class test6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number:");
        int number =sc.nextInt();
        String result=(number%4==0)? "even":"odd";
        System.out.println(result);
    }
}
