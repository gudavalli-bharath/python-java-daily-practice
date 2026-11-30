import java.util.Scanner;
public class student_eligibility {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter age :");
        int age=sc.nextInt();
        System.out.println("enter marks:");
        int marks=sc.nextInt();
        System.out.println(age>=18 && marks>=35);
    }
    
}
