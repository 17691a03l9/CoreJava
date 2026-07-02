package day10_collections;
import java.util.*;
public class LinkedListDemo {
	public static void main(String[] args) {
	LinkedHashSet<String> cities = new LinkedHashSet<>();

	cities.add("Hyderabad");
	cities.add("Bangalore");
	cities.add("Chennai");
    Collections.addAll(cities,"Vizag");
	System.out.println(cities);
}
}
