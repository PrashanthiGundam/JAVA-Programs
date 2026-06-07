class FunctionHello{
    public static void sayHello(String name) {
        System.out.println("Hello"+ name);
    }
    public static int add(int a,int b,int c){
        return a+b+c;
    }
    public static int mul(int a,int b,int c){
        return a*b*c;
    }
    class FunArea{
    public static double area(double r){
        return 3.14*r*r;
    }
   
    public static void main(String[] args) {
        sayHello("prash");
        sayHello("sal");
        int result = add(5, 10, 15);
        System.out.println("Sum: " + result);
        int result2 = mul(5, 10, 15);
        System.out.println("Product: " + result2);
    
        System.out.println("Area: " + FunArea.area(5.0));
    }
}
}