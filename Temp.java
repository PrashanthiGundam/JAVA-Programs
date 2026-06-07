import java.util.*;
class Temp{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String temp=sc.nextLine();
        if(temp=="high")
        {
            System.out.println("No playing");
        }
        else if(temp=="medium")
        {
            String cloudy=sc.nextLine();
            if(cloudy=="yes")
            {
                System.out.println("no play");
            }
            else{
                System.out.println("yes play");
            }
        }
            else if(temp=="low")
            {
                String rainy=sc.nextLine();
                if(rainy=="yes")
                {
                    System.out.println("no play");
                }
                else{
                    System.err.println("yes play");
                }
            }
        }
    }
