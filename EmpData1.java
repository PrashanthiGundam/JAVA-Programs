

class Employee1{
    int id;
    String name;
    float salary;
    String email;
    String role;
    public Employee1(int id,String name,float salary,String email,String role){
        this.id=id;
        this.name=name;
        this.salary=salary;
        this.email=email;
        this.role=role;
}
    public void displayDetails() {
        System.out.println("Id is"+this.id);
        System.out.println("name is"+this.name);
        System.out.println("salary is"+this.salary);
        System.out.println("email is"+this.email);
        System.out.println("role is"+this.role);
    }
}
    public class EmpData1
    {
        public static void main(String[] args) {
            Employee1 e1=new Employee1(569,"prash",87906.79f,"prash@gmail.com","developer");
            e1.displayDetails();
        }
}
