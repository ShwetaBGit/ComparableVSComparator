package com.dto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparableTest {

	public static void main(String[] args) {

//1.Comparable provide single sorting order
//2. Natural sorting order

		List<Emp> list = new ArrayList<>();
		Emp emp1 = new Emp();
		emp1.setId(901);
		emp1.setName("Z");
		emp1.setSalary(90000);
		list.add(emp1);

		Emp emp2 = new Emp();
		emp2.setId(302);
		emp2.setName("B");
		emp2.setSalary(55000);
		list.add(emp2);

		Emp emp3 = new Emp();
		emp3.setId(101);
		emp3.setName("A");
		emp3.setSalary(59000);
		list.add(emp3);

		System.out.println("Before sorting:" + list);
		Collections.sort(list);

		System.out.println("After sorting:" + list);
	}

}
