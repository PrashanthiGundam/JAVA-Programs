interface Animal{
    int legs=4;
    public void eat();
    public void sound();
}
class Cat implements Animal{
    public void eat()
    {
        System.out.println("eat fish");
    }
    public void sound()
    {
        System.out.println("Meooow");
    }

}
class Lion implements Animal{
    int legs=2;
    public void eat()
    {
        System.out.println("eat meat");
    }
    public void sound()
    {
        System.out.println("roar");
    }
    public void hasLegs()
    {
        System.out.println("4");
    }
}
class InterfaceEx{
    public static void main(String[] args) {
        Cat c1=new Cat();
        c1.eat();
        c1.sound();
    }
}