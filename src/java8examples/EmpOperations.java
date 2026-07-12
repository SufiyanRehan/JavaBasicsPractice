package java8examples;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class EmpOperations {

	public static void main(String[] args) {
		List<Employee> employeeList = new ArrayList<Employee>();
		employeeList.add(new Employee(111, "Jiya Brein", 32, "Female", "HR", 2011, 25000.0));
		employeeList.add(new Employee(122, "Paul Niksui", 25, "Male", "Sales And Marketing", 2015, 13500.0));
		employeeList.add(new Employee(133, "Martin Theron", 29, "Male", "Infrastructure", 2012, 18000.0));
		employeeList.add(new Employee(144, "Murali Gowda", 28, "Male", "Product Development", 2014, 32500.0));
		employeeList.add(new Employee(155, "Nima Roy", 27, "Female", "HR", 2013, 22700.0));
		employeeList.add(new Employee(166, "Iqbal Hussain", 43, "Male", "Security And Transport", 2016, 10500.0));
		employeeList.add(new Employee(177, "Manu Sharma", 35, "Male", "Account And Finance", 2010, 27000.0));
		employeeList.add(new Employee(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0));
		employeeList.add(new Employee(199, "Amelia Zoe", 24, "Female", "Sales And Marketing", 2016, 11500.0));
		employeeList.add(new Employee(200, "Jaden Dough", 38, "Male", "Security And Transport", 2015, 11000.5));
		employeeList.add(new Employee(211, "Jasna Kaur", 27, "Female", "Infrastructure", 2014, 15700.0));
		employeeList.add(new Employee(222, "Nitin Joshi", 25, "Male", "Product Development", 2016, 28200.0));
		employeeList.add(new Employee(233, "Jyothi Reddy", 27, "Female", "Account And Finance", 2013, 21300.0));
		employeeList.add(new Employee(244, "Nicolus Den", 24, "Male", "Sales And Marketing", 2017, 10700.5));
		employeeList.add(new Employee(255, "Ali Baig", 23, "Male", "Infrastructure", 2018, 12700.0));
		employeeList.add(new Employee(266, "Sanvi Pandey", 26, "Female", "Product Development", 2015, 28900.0));
		employeeList.add(new Employee(277, "Anuj Chettiar", 31, "Male", "Product Development", 2012, 35700.0));
		
		for(Employee e:employeeList) {
			//System.out.println(e);
		}
		
		
		//Count how many male and female in  emp list
		
		Map<String, Long > map =
				employeeList.stream().collect(Collectors.groupingBy(Employee::getGender,Collectors.counting()));
	//	System.out.println(map);

		//Map<String,Long> malefemale =employeeList.stream().collect(Collectors.groupingBy(Employee::getGender,Collectors.counting()));
		Map<String,Long> malefemale= employeeList.stream().collect(Collectors.groupingBy(Employee::getGender,Collectors.counting()));
		System.out.println("Male and Female Count is :"+malefemale);

		
		//print name of all department
		//employeeList.stream().map(Employee::getDepartment).distinct().forEach(System.out::println);
		
		//employeeList.stream().map(Employee::getDepartment).distinct().forEach(System.out::println);
		
		
		//Find hihghest Salary
		
		Optional<Employee> emp = employeeList.stream().collect(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)));
		Employee e= emp.get();
		//System.out.println(e.getSalary()  +  e.getName());

		Optional<Employee> emp11 =employeeList.stream().collect(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)));
		Employee e11= emp11.get();
		System.out.println("EMP Name is:"+e11.getName() + " AND SALARY IS: "+ e11.getSalary());
		
		//print name and id who salary greter then 10000
		Map<Integer,String> nameAndId =employeeList.stream()
				.filter(e34->e34.getSalary()>30000)
				.collect(Collectors.toMap(Employee::getId,Employee::getName));
		System.out.println("Id and NAME IS ::"+nameAndId);
		
		
		//second way for highest salary or find highest Number
		Double maxSalary = employeeList.stream().map(Employee::getSalary).max(Double::compare).get(); 
		System.out.println(maxSalary);
		employeeList.stream().filter(e1->e1.getSalary() == maxSalary).forEach(System.out::println);
		
		
		//top 5 salary
		//employeeList.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).limit(5).forEach(System.out::println);
		
		employeeList.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).limit(3).forEach(System.out::println);
		employeeList.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).limit(5).forEach(System.out::println);

		employeeList.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).limit(5).forEach(System.out::println);
		//Names of emp who join after 2015
		
		employeeList.stream().filter(i ->i.getYearOfJoining()>2015).map(Employee::getName).forEach(System.out::println);
		
		//count no of emp in each department
		Map<String,Long> deptCount = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
		System.out.println("Emp in Each Dept is"+deptCount);
		
		List<Employee> list =employeeList.stream().filter(s->s.getSalary()>20000).collect(Collectors.toList());
	//	System.out.println("List Is"+list);
		
	//	employeeList.stream().map(Employee::getGender).collect(Collectors.maxBy(Comparator.comparing(Employee::getAge)));

	//Count Male and Female in each department
		Map<String,Map<String,Long>> count= employeeList.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment,Collectors.groupingBy(Employee::getGender,Collectors.counting())));
		System.out.println(count);

		Map<String,Long> empCpunting= employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
		System.out.println("EMPCputing"+empCpunting);

		Long  femaleCount=
				employeeList.stream().filter(f->f.getGender().equals("female")).count();

	}

}