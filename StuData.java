class Student{
    String name;
    int id;
    int age;
    public Student(String name,int id,int age){
        this.name=name;
        this.id=id;
        this.age=age;
    }
    public void displayData(){
        System.out.println("name:"+name);
        System.out.println("id:"+id);
        System.out.println("age:"+age);
    }

}
public class StuData{
    public static void main(String[] args) {
        Student s1=new Student("prash",569,20);
        s1.displayData();
    }
}