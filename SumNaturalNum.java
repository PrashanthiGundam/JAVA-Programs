class SumNaturalNum{
    public static int nat(int n){
        if(n==1){
            return 1;
        }
        else{
            return n+nat(n-1);
        }
        
    }
    public static void main(String[] args) {
        int n=5;
        System.out.println(+nat(n));
    }
}