public class GirlBoy{
    public static void main(String[] args) 
    {
        int[] marks={14,23,31,67,32,75};
        char gender='b';
        int sum=0;
        int sum1=0;
            if (gender=='g')
            {
                for(int i=0;i<marks.length;i+=2)
                {
                sum+=marks[i];
                }
        }
        else{
            for(int i=1;i<marks.length;i+=2)
        {
            sum1+=marks[i];
        }
    }
        System.out.println(sum);
        System.out.println(sum1);
    }
}