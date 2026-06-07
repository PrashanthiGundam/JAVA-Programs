class Greatest{
    public static void main(String[] args) {
        int a=7,b=5;
        System.out.println("Before swap is:"+a+"and b is: "+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After swap is"+a+"and b is: "+b);
    }
}