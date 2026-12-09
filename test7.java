import java.util.Scanner;
public class test7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number 1:");
        int number1=sc.nextInt();
        System.out.println("enter number 2:");
        int number2 = sc.nextInt();
        if(number1>number2){
            System.out.println("number 1 is largest");
        }else{
            System.out.println("number 2  is largest");
        }
        sc.close();
    }
}
