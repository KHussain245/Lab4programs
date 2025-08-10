package lab4programs;

import java.util.ArrayList;
import java.util.Collections;

public class ProductList {
	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList();
		list.add("Laptop");
		list.add("Mobile");
		list.add("Adapter");
		list.add("Cycle");
		list.add("Books");
		
		System.out.println("Before Sorting the Products :"  + list);
		Collections.sort(list);
		System.out.println();
		System.out.println("After Sorting the Products : " +list);
	}
}
