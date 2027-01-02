package com.java8features;

import java.util.function.Predicate;

public class PredicateExample1 {

	public static void main(String[] args) {
		//Check Even or Odd Number
		Predicate<Integer> p=(i)->i%2==0;
		System.out.println(p.test(20));
		System.out.println(p.test(15));
		System.out.println("--------------");

		//Check Positive Number
		 Predicate<Integer> p1 = (i) -> i > 0;
	        System.out.println(p1.test(10));
	        System.out.println(p1.test(-5));
	        System.out.println(p1.test(0));
			System.out.println("--------------");

	        //Check Salary Greater Than 30,000
	        Predicate<Double> p2 = (d) -> d > 30000.00;
	        System.out.println(p2.test(45000.00));
	        System.out.println(p2.test(25000.00));
			System.out.println("--------------");

	        //Check Age Eligible for Voting
	        Predicate<Integer> p3 = (age) -> age >= 18;
	        System.out.println(p3.test(21));
	        System.out.println(p3.test(15));
			System.out.println("--------------");

	        //Check Whether a given Number Is Divisible by 5
	        Predicate<Integer> p4 = (n) -> n % 5 == 0;
	        System.out.println(p4.test(25));
	        System.out.println(p4.test(22));
	}

}
