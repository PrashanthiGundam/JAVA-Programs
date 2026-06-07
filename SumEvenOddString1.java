class SumEvenOddString1{
    public static int evenArraySum(int nums[]){
        int sum=0;
        for(int ele:nums){
            if(ele%2==1){
                sum+=ele;
            }  
        }
        return sum;
    }

    public static void main(String[] args) {
        SumEvenOddString1 eo=new SumEvenOddString1();
        int[] nums={1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("Sum of odd numbers: " + evenArraySum(nums));
    }

}