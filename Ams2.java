class Ams2{
    public static void main(String[] args) {
        int count=0,rem,temp;
        int n=123; 
        temp=n;
        int temp1=n;

        while(n>0)
        {
            rem=n%10;
            count++;
            n=n/10;
        }
        int sum=0,base;
        while(temp>0)
        {
            base=temp%10;
            sum=sum+(int)Math.pow(base, count);
            temp=temp/10;
        }
        if(sum==temp1)
        {
            System.out.println("armstrong number");
        }
        else
        {
            System.out.println("not an armstrong number");
        }
    }


}