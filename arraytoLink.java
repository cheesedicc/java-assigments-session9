package linkedList;

import java.util.ArrayList;
import java.util.LinkedList;

public class arraytoLink {
    public static void main(String[] args) {
        LinkedList<String> students = new LinkedList<String>();
        students.add("Arwa");
        students.add("Maryam");
        students.add("Yusuf");
        students.add("Joseph");
        students.add("Neva");

        System.out.println(students.get(2)); // get the specific value by index
        System.out.println(students.size()); // Length of array list

        System.out.println("\n");

        for (String name : students) { // foreach in JAVA
            System.out.println(name);
        }

        System.out.println();

        students.remove(3); // remove joseph, and Neva will replace his index
        for (String name : students) { // foreach in JAVA
            System.out.println(name);
        }

        System.out.println();

        students.set(3, "Dalia");
        for (String name : students) { // foreach in JAVA
            System.out.println(name);
        }
        System.out.println();
        students.clear();
        System.out.print(students.size());
    }
}
