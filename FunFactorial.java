class FunFactorial{
    public static int fact(int n){
        //base case
        if(n==1){
            return 1;
        }
        //recurssive call
        else{
            return n*fact(n-1);
        }
    }
    public static void main(String[] args) {
        int n=5;
        System.out.println("factorial:"+fact(n));
    }

}