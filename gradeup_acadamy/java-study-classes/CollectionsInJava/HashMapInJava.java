// A HashMap stores data as key-value pairs.

import java.util.HashMap;

public class HashMapInJava {

    public static void main(String[] args) {

        HashMap<Integer, String> employees = new HashMap<>();

        employees.put(101, "Rahul");
        employees.put(102, "Amit");
        employees.put(103, "Neha");

        System.out.println(employees.get(102));

        employees.put(102, "Amit Kumar");

        System.out.println("All employees:");

        for (var entry : employees.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        employees.remove(103);

        System.out.println("Total: " + employees.size());
    }
}