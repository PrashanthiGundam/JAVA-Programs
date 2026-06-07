//reverse the array elements

class ReverseArray{
    public static void main(String[] args) {
        int[] arr={18,2,30,4,50,60};
        //int rev=arr[arr.length-1];
        for(int i=arr.length-1;i>=0;i--){
            System.out.println(arr[i]);
        }
    }
}