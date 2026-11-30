import java.util.Scanner;
public class arthmetic_operators{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a value:");
        int a=sc.nextInt();
        System.out.println("enter b value:");
        int b=sc.nextInt();
        System.out.println("the addition is:"+(a+b));
        System.out.println("the subtraction is:"+(a-b));
        System.out.println("the multiplication is:"+(a*b));
        System.out.println("the division is:"+(a/b));
        System.out.println("the moduluo division is:"+(a%b));
        sc.close();
    }
}