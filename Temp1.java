import java.util.*;
class Temp1{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("temp:?");
        String temp=sc.nextLine();
        if(temp.equals("high"))
        {
            System.out.println("no");
        }
        else if(temp.equals("medium"))
        {
            System.out.println("cloudy");
            boolean cloudy=sc.nextBoolean();
        if(cloudy==true){
            System.out.println("yes play");
        }
        else{
            System.out.println("yes play;");
        }
        }
        }
}

        