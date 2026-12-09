import java.util.Scanner;
public class test5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number:");
        int number =sc.nextInt();
        if(number>=8){
            System.out.println("postive");
        }else{
            System.out.println("negative");
        }
    sc.close();
    }
}
