class Employee{
    int ID;
    String name;
    double salary;

    Employee(int ID, String name, double salary){
        this.ID = ID;
        this.name = name;
        this.salary = salary;
    }

    void work(){
        System.out.println(name+" is working");
    }

    double getSalary(){
        return salary;
    }
}
class HRManager extends Employee{
    
    Employee[] emp;
    int count=0;
    
    HRManager(int ID, String name, double salary, int size){
        super(ID, name, salary);
        emp = new Employee[size];
    }
    void work(){
        System.out.println(name+" is working");
    }
    void addEmp(Employee e){
        if(count < emp.length){
            emp[count] = e;
            count++;
            System.out.println("employee name : "+e.name);
        }
        else{
            System.out.println("employee list is full...!");
        }

    }
    void showEmployee() {
            System.out.println("employee list : ");

            for(int i=0; i<count; i++){
                
            }
        }
        
}


public class EmployeeDemo {
    public static void main(String[] args) {
        
    }
}
