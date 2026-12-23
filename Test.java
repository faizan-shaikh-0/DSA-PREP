 import java.util.Objects;
class Employee {
    int id; String name;
    Employee(int id, String name) { this.id = id; this.name = name; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee e)) return false;
        return id == e.id && Objects.equals(name, e.name);
    }
    // Without this, set.contains(new Employee(1,"A")) can return false
    @Override public int hashCode() { return Objects.hash(id, name); }
}



public class Test {
    
public static void main(String args[]){
        Employee emp=new Employee(1,"faizan");
           
        emp.hashCode();
        emp.equals(emp);
        
}
}
