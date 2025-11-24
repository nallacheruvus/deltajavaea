package com.sa.cls;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * This class demonstrates various sorting mechanisms for a list of Employees and Persons.
 * @author [Your Name]
 */
public class MnClsD {

	/**
	 * The main method, serving as the entry point for the application.
	 * It initializes arrays for employee data, creates a list of Employees, and prints the list.
	 *
	 * @param args Command line arguments (not used in this application).
	 */
	public static void main(String[] args) {
		int[] arr1= {121,32,43,1,7};
		String[] arr2= {"Hanifa","Amjad","Anshuman","Daniel","Anusha"};
		String[] arr3= {"Hanifa@yahoo.com","Amjad@yahoo.com","Anshuman@yahoo.com","Daniel@yahoo.com","anusha@yahoo.com"};
		List<Employees> li=new ArrayList<Employees>();
		for(int a=0;a<arr1.length;a++) {
			Employees e=new Employees(arr1[a],arr2[a],arr3[a]);
			li.add(e);
		}

		System.out.println(li);
	}

	/**
	 * Sorts a list of Employees using a lambda expression for comparison based on employee ID.
	 *
	 * @param li The list of Employees to be sorted.
	 */
	private static void methSortLamA(List<Employees> li) {
		Collections.sort(li,(Employees a,Employees b)->{if(a.getId()>b.getId()) {return 0;}else {return -1;}});
	}

	/**
	 * Sorts a list of Employees using a lambda expression assigned to a Comparator interface.
	 * Comparison is based on employee ID.
	 *
	 * @param li The list of Employees to be sorted.
	 */
	private static void methWithLam(List<Employees> li) {
		Comparator<Employees> compa=(Employees a,Employees b)->{
			if(a.getId()>b.getId()) {
				return 0;
			}else {
				return -1;
			}
		};
		Collections.sort(li, compa);
	}

	/**
	 * Sorts a list of Employees using an anonymous inner class implementing the Comparator interface.
	 * Comparison is based on employee ID. The sorted list is also printed to the console.
	 *
	 * @param li The list of Employees to be sorted.
	 */
	private static void methAnonComp(List<Employees> li) {
		Collections.sort(li,new Comparator<Employees>() {
			@Override
			public int compare(Employees o1, Employees o2) {
				if (o1.getId() > o2.getId()) {
					return 0;
				} else {
					return -1;
				}
			}
		});
		System.out.println(li);
	}

	/**
	 * Creates a list of Person objects from provided arrays and sorts them using the Person's natural ordering
	 * (as defined by its own compare method if it implements Comparator, or an external Comparator).
	 * The sorted list is then printed to the console.
	 *
	 * @param arr1 An array of integers representing person IDs.
	 * @param arr2 An array of strings representing person names.
	 * @param arr3 An array of strings representing person email addresses.
	 */
	private static void perSort(int[] arr1, String[] arr2, String[] arr3) {
		List<Person> li=new ArrayList<Person>();
		for(int i=0;i<arr1.length;i++) {
			Person p=new Person(arr1[i],arr2[i],arr3[i]);
			li.add(p);
		}
		Collections.sort(li, new Person());
		System.out.println(li);
	}

}

