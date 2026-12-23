import java.util.Scanner;
public class arthmatic {
    public static void main(String args[]){
        Scanner sc =new Scanner (System.in);
        System.out.println("enter your numbers");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("addition " +(a+b));
        System.out.println("multipication " +(a*b));
        System.out.println("division " +(a/b));
        System.out.println("subtraction " +(a-b));
        System.out.println("modulus " +(a%b));
        sc.close();
    }
}
