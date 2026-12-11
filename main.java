
import java.util.Scanner;

public class main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int choice;
        do {
            System.out.println("--menu--");
            System.out.println("1.home");
            System.out.println("2.profile");
            System.out.println("3.settings");
            System.out.println("4.exit");
            choice=sc.nextInt();        
        }while (choice!=0);
        System.out.println("program existed");
        sc.close(); 

    }
    
}
