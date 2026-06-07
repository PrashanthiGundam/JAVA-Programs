class SumEvenOddString{
    public static int evenArraySum(int nums[]){
        int sum=0;
        for(int ele:nums){
            if(ele%2==0){
                sum+=ele;
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        SumEvenOddString eo=new SumEvenOddString();
        int[] nums={1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("Sum of even numbers: " + evenArraySum(nums));
    }

}