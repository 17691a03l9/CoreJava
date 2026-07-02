package day10_collections;
import java.util.*;    
public class TreeSetDemo {
	public static void main(String[] args) {
	TreeSet<Integer> marks = new TreeSet<>();

	marks.add(90);
	marks.add(70);
	marks.add(100);
	marks.add(80);

	System.out.println(marks);
	HashMap<Integer, String> students = new HashMap<>();

	students.put(101, "Venu");
	students.put(102, "Rahul");
	students.put(103, "Manoj");
	System.out.println(students);
	System.out.println(students.get(102));
	students.remove(103);
	System.out.println(students.containsKey(103));
	System.out.println(students.containsValue("Rahul"));
	}
}
