class FunAddMul{
   // public static void AddMul(int a,int b,int c) {
   public void AddMul(int a,int b,int c) {
        System.out.println(a+b+c);
        System.out.println(a*b*c);
    }
    public static void main(String[] args) {
        FunAddMul am=new FunAddMul();
        System.out.println("Addition and Multiplication:");
        am.AddMul(5, 10, 15);
    }
}