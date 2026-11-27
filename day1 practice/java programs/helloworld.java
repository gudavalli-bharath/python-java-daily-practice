import java.util.Scanner;
public class helloworld{
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter a name:");
    String name=sc.next();
    System.out.println("hello " + name);
    System.out.println("enter your age:");
    int age=sc.nextInt();
    if(age>18){
        System.out.println(name+" you are eligible to vote");
    }
    else{
        System.out.println(name+" you are not eligible to vote");
    }
}
}