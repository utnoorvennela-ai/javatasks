package com.collectionsframework;

import java.util.Objects;

public class Employee {
	int eid;
	String ename;
	double salary;
	
	public Employee(int eid, String ename, double salary) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return  eid + " " + ename + " " + salary ;
	}

	@Override
	public int hashCode() {
		return Objects.hash(eid, ename, salary);
	} 
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		
		if (obj == null || getClass() != obj.getClass())
			return false;
		Employee emp = (Employee) obj;
		return eid == emp.eid && Objects.equals(ename, emp.ename)
				&& Double.compare(salary, emp.salary)==0;
	}

	
	

	
	
	

}
