
class Employee{
    int id=569;
    static String name="Prash";
    float salary=678890.23f;
    String email="prash@gmail.com";
    String role="Dev";

    public static void display(){
        System.out.println("Name is:"+name);
    }


}
class EmpData{
    public static void main(String[] args) {
        Employee e1=new Employee();
        System.out.println(e1.name);
        
    }
}