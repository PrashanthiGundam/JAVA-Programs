//second largest element from an array

class SecondMaxArr{
    public static void main(String[] args) {
        int[] arr={10,8,9,70,60,5};
        int fmax=Integer.MIN_VALUE; 
        int smax=Integer.MIN_VALUE; 

    for(int ele : arr){
        if(ele>fmax)
        {
           
            smax=fmax;
            fmax=ele;
        }
        else if(ele > smax && ele!=fmax){
            smax=ele;
        }
        }
        if(smax==Integer.MIN_VALUE){
        System.out.println(-1);
        }
        else{
            System.out.println(smax);
        }
    }
}