import java.util.Scanner;
public class assignment_operators { //classs 
    public static void main(String[] args){ //main
        Scanner sc=new Scanner(System.in); //scanner class
        System.out.println("enter a value:"); // input evadaniki
        int a=sc.nextInt(); //input decimals loo vundhi soo manam int type vadatam taruvata next line ki veltam 
        a+=5; //a value ki 5 assign chestundhi
        System.out.println("the a value is:"+a); //a print cheyadaniki vadatam
        a-=5; //a value nunchi 5 subtract chestundhi
        System.out.println("the a value is:"+a); //a value print chestundhi
        a*=2; //a value ni 2 tho multiply chestundhi.
        System.out.println("the a value is:"+a); //a value print chestundhi
        a/=3; //a value ni divide chestundhi
        System.out.println("the a value is:"+a); // a value  ni divide chestundhi
        a%=2; //a value ni modulo division chestundhi.
        System.out.println("the a value is:"+a); //a value ni print chestundhi
    }
}
