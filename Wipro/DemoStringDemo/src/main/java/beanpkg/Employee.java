package beanpkg;

import org.springframework.beans.factory.annotation.Autowired;

public class Employee {
	private int eid;
	private String name;
	private int sal;
	private Department dept;
	public int getEid() {
		return eid;
	}
	
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employee(int eid, String name, int sal, Department dept) {
		super();
		this.eid = eid;
		this.name = name;
		this.sal = sal;
		this.dept = dept;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getSal() {
		return sal;
	}
	public void setSal(int sal) {
		this.sal = sal;
	}
	public Department getDept() {
		return dept;
	}
	@Autowired
	public void setDept(Department dept) {
		this.dept = dept;
	}
	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", name=" + name + ", sal=" + sal + ", dept=" + dept + "]";
	}

}
