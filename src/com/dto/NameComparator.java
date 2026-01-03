package com.dto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class NameComparator implements Comparator<Emp> {

	@Override
	public int compare(Emp o1, Emp o2) {
		return o1.getName().compareTo(o2.getName());
	}

	public static void main(String[] args) {
		List<Emp> list = new ArrayList<>();
		Emp emp1 = new Emp();
		emp1.setId(901);
		emp1.setName("C");
		emp1.setSalary(90000);
		list.add(emp1);

		Emp emp2 = new Emp();
		emp2.setId(302);
		emp2.setName("N");
		emp2.setSalary(55000);
		list.add(emp2);

		Emp emp3 = new Emp();
		emp3.setId(101);
		emp3.setName("A");
		emp3.setSalary(59000);
		list.add(emp3);

		Emp emp4 = new Emp();
		emp4.setId(901);
		emp4.setName("B");
		emp4.setSalary(90000);
		list.add(emp4);

		System.out.println("Before sorting:" + list);
		Collections.sort(list);

		System.out.println("After sorting by name:" + list);
		Collections.sort(list, new NameComparator());

		Collections.sort(list, Comparator.comparing(Emp::getName));
		Collections.sort(list, Comparator.comparing(Emp::getName).reversed());
		System.out.println("After sorting by name by using lambda:" + list);

		// If Id(any data which comparing) is duplicate then it will sort by name
		list.sort(Comparator.comparing(Emp::getId).thenComparing(Emp::getName));
		System.out.println("Sorted BY using Id and Name::" + list);
	}

}
