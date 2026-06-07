class Fibonacci{
    public static int fib(int n){
        if(n==0 || n==1){
            return n;
        }
        else{
            return fib(n-1)+fib(n-2);
        }
    }
    public static void main(String[] args) {
        int n=6;
        System.out.println(+fib(n));
        System.out.println(+fib(n-1));
        System.out.println(+fib(n-2));
        System.out.println(+fib(n-3));
        System.out.println(+fib(n-4));
        System.out.println(+fib(n-5));
        System.out.println(+fib(n-6));
        System.out.println(+fib(n-(n-1)));
    }
}