import java.util.Scanner;
public class voter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your marks:");
        int marks =sc.nextInt();
        if(marks>=18){
           System.out.println("pass");

           if(marks>=47){
              System.out.println("distinction");
           }else{
            System.out.println("not a distinction");
           }
        }else{
            System.out.println("fail");
        }
        sc.close();

    



    }
}
