package Mainpkg;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import beanpkg.Employee;

public class MainFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		Employee e= context.getBean(Employee.class);
		System.out.println(e.toString());
		
	}

}
