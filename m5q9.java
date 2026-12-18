
import java.util.*;

public class m5q9 {
    public static void main(String[] args) {

        // ArrayList
        ArrayList<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");

        System.out.println("ArrayList Elements:");
        for (String item : list) {
            System.out.println(item);
        }

        // HashSet
        HashSet<String> set = new HashSet<>();
        set.add("Apple");
        set.add("Banana");
        set.add("Mango");

        System.out.println("\nHashSet Elements:");
        for (String item : set) {
            System.out.println(item);
        }

        // HashMap
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Jay");
        map.put(2, "Rahul");
        map.put(3, "Amit");

        System.out.println("\nHashMap Elements:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}
