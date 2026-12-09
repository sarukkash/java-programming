import java.util.Scanner;
public class switchcase {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter a number:");
        int day=sc.nextInt();
        switch (day){
            case 1 :
                System.out.println("pincode");
                break;
            case 2 :
                System.out.println("deposite");
                break;
            case 3 :
                System.out.println("withdraw");
                break;
            case 4 :
                System.out.println("account no");
                break;
            default:
                System.out.println("balanace");         
        }
    }
}
