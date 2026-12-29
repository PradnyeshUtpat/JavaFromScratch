package Collections;

import java.security.KeyStore;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.stream.Gatherer;

class TreeMapcomparator implements Comparator<Employee> {
    @Override
    public int compare(Employee o1, Employee o2) {
        return Integer.compare(o1.getId() + o1.getName().length(),o2.getId() + o2.getName().length());
    }
}
public class Treemap {
    static void main() {
        Employee e1 = new Employee(5,"Virat Kohli");
        Employee e2 = new Employee(1,"Rohit Sharma");
        Employee e3 = new Employee(7,"Mahendra Singh Dhoni");
        Employee e4 = new Employee(4,"Hardik Pandya");
        Comparator<Employee> comp = Comparator.comparing(Employee::getId);
        Comparator<Employee> comp2 = Comparator.comparing(Employee::getName);


        //SortedMap<Employee, Integer> map = new TreeMap<Employee, Integer>((a,b) -> a.getName().length() - b.getName().length());
        SortedMap<Employee, Integer> map = new TreeMap<Employee, Integer>(new TreeMapcomparator());


        map.put(e1,2010);
        map.put(e2,2009);
        map.put(e3,2002);
        map.put(e4,2013);

        for(Map.Entry<Employee, Integer> e:map.entrySet()){
            System.out.println(e.getKey().getId() + " " + e.getKey().getName().length() +  " - " + e.getValue());
        }

        SortedMap<Integer,Integer> map2 = new TreeMap<>(Comparator.reverseOrder());
        map2.put(1,2010);
        map2.put(2,2009);
        map2.put(3,2013);
        map2.put(4,2013);

        for(Map.Entry<Integer,Integer> e:map2.entrySet()){
            System.out.println(e.getKey() + " - " + e.getValue());
        }

    }
}
