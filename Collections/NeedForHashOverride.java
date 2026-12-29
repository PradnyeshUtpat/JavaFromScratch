package Collections;
import java.util.LinkedHashMap;
import java.util.Map;


class Employee {

    private int id;
    private String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Employee)) {
            return false;
        }

        Employee other = (Employee) obj;

        return this.id == other.id;
    }
}

public class NeedForHashOverride {

    public static void main(String[] args) {

        Map<Employee, String> map = new LinkedHashMap<>();

        Employee e1 = new Employee(101, "Rahul");
        Employee e2 = new Employee(101, "Rahul");

        map.put(e1, "Software Engineer");

        map.put(e2, "Senior Software Engineer");
        System.out.println(map.size());

        System.out.println(map.get(e1));
        System.out.println(map.get(e2));
    }
}