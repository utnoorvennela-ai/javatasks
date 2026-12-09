package com.oops;

class Employee3 {
	int employeeId;
	String name;
	double salary;

	void work() {
		System.out.println("Employee is working");
	}

	void display() {
		System.out.println("Employee Id:" + employeeId);
		System.out.println("Employee Name:" + name);
		System.out.println("Employee Salary:" + salary);
	}
}

class Developer1 extends Employee3 {
	private String prgmgLanguage;
	private String projectName;

	public void setPrgmgLanguage(String prgmgLanguage) {
		this.prgmgLanguage = prgmgLanguage;
	}

	public String getPrgmgLanguage() {
		return prgmgLanguage;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getProjectName() {
		return projectName;
	}

	void work() {
		System.out.println("Developer writes Java code");
	}

}

class Tester extends Employee3 {
	private String testingTool;
	private String testingType;

	public void setTestingTool(String testingTool) {
		this.testingTool = testingTool;
	}

	public String getTestingTool() {
		return testingTool;
	}

	public void setTestingType(String testingType) {
		this.testingType = testingType;
	}

	public String getTestingType() {
		return testingType;
	}

	void work() {
		System.out.println("Tester tests applications");
	}
}

class Manager extends Employee3 {
	private int teamSize;
	private String department;

	public void setTeamSize(int teamSize) {
		this.teamSize = teamSize;
	}

	public int getTeamSize() {
		return teamSize;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getDepartment() {
		return department;
	}

	void work() {
		System.out.println("Manager manages the team");
	}

}

public class EmployeePortal {

	public static void main(String[] args) {
		Developer1 d = new Developer1();
		d.employeeId = 101;
		d.name = "Ram";
		d.salary = 50000.00;
		d.setPrgmgLanguage("Java");
		d.setProjectName("Library Management System");

		System.out.println("=====Developer Details=====");
		d.display();
		System.out.println("Programming Language:" + d.getPrgmgLanguage());
		System.out.println("Project Name:" + d.getProjectName());
		System.out.println();

		Tester t = new Tester();
		t.employeeId = 102;
		t.name = "Harsha";
		t.salary = 50000.00;
		t.setTestingTool("Selenium");
		t.setTestingType("Automation Testing");

		System.out.println("=====Tester Details=====");
		t.display();
		System.out.println("Testing Tool:" + t.getTestingTool());
		System.out.println("Testing Type:" + t.getTestingType());
		System.out.println();

		Manager m = new Manager();
		m.employeeId = 103;
		m.name = "Virat";
		m.salary = 50000.00;
		m.setTeamSize(10);
		m.setDepartment("B.Tech");

		System.out.println("=====Manager Details=====");
		m.display();
		System.out.println("Team Size:" + m.getTeamSize());
		System.out.println("Department:" + m.getDepartment());
		System.out.println();

	}

}
