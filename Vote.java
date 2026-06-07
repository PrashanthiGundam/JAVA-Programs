import java.util.Scanner;
class Vote
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
   

        System.out.println("enter age");
        int age=sc.nextInt();
        System.out.println((age>=18)?"eligible":"not eligible"); //System.out.println((age>=18)?("eligible"):("not eligible"));
    }
}