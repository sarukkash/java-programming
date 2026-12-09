import java.util.Scanner;
public class test10{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in );
        System.out.println("enter x:");
        int x = sc.nextInt();
        System.out.println("enter y:");
        int y = sc.nextInt();
        System.out.println("enter z:");
        int z = sc.nextInt();
        if(x>y&&y>z){
            System.out.println("x is largest");
        }
        else if(y>x&&y>z){
            System.out.println("y is largest");
        }
        else{
            System.out.println("z is largest");
        }
    }
}         