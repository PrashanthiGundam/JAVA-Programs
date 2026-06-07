import java.util.*;
public class EvenOdd{
 public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter a number:");
        int n=sc.nextInt();
        if((n&1)==0)
        {
        System.out.println("even");
        }
        System.out.println("odd");
        }
    }