import java.util.Scanner;
public class elseif {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("enter units:");
        int units=sc.nextInt();
        double bill;
        if(units<0){
            System.out.println("invalid unit");
        }
        else if(units<=100){
            bill=units*1.5;
            System.out.println("Bill:"+bill);
        }
        else if(units<=200){
            bill=units*2;
            System.out.println("Bill:"+bill);
        }
        else if(units<=300){
            bill=units*8;
            System.out.println("Bill:"+bill);
        }
        else{
            bill=units*10;
            System.out.println("Bill:"+bill);
        }
    }
}
