class ReverseArrayFun {
    public static void reverseArray(int arrs[]){
        for(int i=arrs.length-1;i>=0;i--){
            System.out.print(arrs[i]+" ");
        }
    }
    public static void main(String[] args) {
        int[] arr={134,674,454,901};//array
        reverseArray(arr);
    }
}