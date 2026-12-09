import java.util.Scanner;
public class test8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the age:");
        int age = sc.nextInt();
        System.out.println("citizenship:");
        String citizenship = sc.next();
        if(age>=18){
            System.out.println("you are major:");
            if(citizenship=="India"){
                System.out.println("you are eligible to vote");
            }else{
                System.out.println("you are not eligible to vote");
            }
        }

    }
}
