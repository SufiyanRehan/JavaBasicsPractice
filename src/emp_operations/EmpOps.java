package emp_operations;



import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

public class EmpOps {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Employee> employeeList = new ArrayList<Employee>();
        
		employeeList.add(new Employee(111, "Jiya Brein", 32, "Female", "HR", 2011, 25000.0));
		employeeList.add(new Employee(122, "Paul Niksui", 25, "Male", "Sales And Marketing", 2015, 13500.0));
		employeeList.add(new Employee(133, "Martin Theron", 29, "Male", "Infrastructure", 2012, 18000.0));
		employeeList.add(new Employee(144, "Murali Gowda", 28, "Female", "Product Development", 2014, 32500.0));
		employeeList.add(new Employee(166, "Iqbal Hussain", 43, "Male", "Security And Transport", 2016, 10500.0));
		employeeList.add(new Employee(177, "Manu Sharma", 35, "Male", "Account And Finance", 2010, 27000.0));
		employeeList.add(new Employee(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0));
		employeeList.add(new Employee(199, "Amelia Zoe", 24, "Female", "IT", 2016, 11500.0));
		employeeList.add(new Employee(111, "Jiya", 32, "Female", "HR", 2011, 35000.0));

		//How many male and female in the organizstion
		
		Map<String,Long> malefemalCount = employeeList.stream()
										  .collect(Collectors.groupingBy(Employee::getGender,Collectors.counting()));
		Map<String,Long> malefemaleCount = employeeList.stream().
											collect(Collectors.groupingBy(Employee::getGender,Collectors.counting()));
		System.out.println("MaleFemalCount "+malefemaleCount);
		
		System.out.println("Male Female Count: " + malefemalCount);
		System.out.println();
		
		//	Query 3.2 : Print the name of all departments in the organization?
		System.out.println("All Department Names");
				employeeList.stream()
							   .map(Employee::getDepartment)
							   .distinct()
							   .forEach(System.out::println);
				System.out.println();
        
				//		Query 3.3 : What is the average age of male and female employees?
				
				Map<String,Double> averagAge= employeeList.stream()
												.collect(Collectors.groupingBy(Employee::getGender,Collectors.averagingInt(Employee::getAge)));
				System.out.println("Average age"+averagAge);
		
				
				//Query 3.4 : Get the details of highest paid employee in the organization?

				
				Optional<Employee> highestpaidemp= employeeList.stream()
						.collect(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)));
				Employee highsalr= highestpaidemp.get();
				System.out.println("Highest Paid Emp Name is "+highsalr.getName()+" = "+highsalr.getSalary());
				
				
				Optional<Employee> highestpaidemp1= employeeList.stream()
						.sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).skip(1).findAny();
				Employee highsalr1= highestpaidemp.get();
				System.out.println("Highest Paid Emp Name is "+highsalr.getName()+" = "+highsalr.getSalary());

				//Query 3.5 : Get the names of all employees who have joined after 2015?

				employeeList.stream()
				.filter(e->e.getYearOfJoining()>=15)
				.map(Employee::getName)
				.forEach(System.out::println);


				//Deapartment Count
				Map<String,Long> count= employeeList.stream()
										.collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
				System.out.println("Department Counting"+count);
				
				System.out.println();

				//Print Names of All Employee

			List<String> empNames = employeeList.stream().map(Employee::getName).collect(toList());
			System.out.println("names of emps"+empNames);


			//Sort By age
		List<Employee> sorted = employeeList.stream()
								.sorted(Comparator.comparing(Employee::getAge)).toList();
		System.out.println("Sort By AGE"+sorted);

		//Filter Employees by  IT Department

		List<Employee>edpat= employeeList.stream().filter(e->"IT".equals(e.getDepartment())).collect(toList());
		System.out.println(edpat);

		//Problem 6: Filter Employees with Salary > 50000
		List<Employee> salry=employeeList.stream().filter(s->s.getSalary()>50000).collect(toList());
		System.out.println("Salary Greater than 50000"+salry);

		//Problem 7: Filter Employees with Age > 30
		List<Employee> age30= employeeList.stream().filter(a->a.getAge()>30).collect(toList());

		System.out.println("Age greater than 30"+age30);
		//Problem 12: Extract Employee Names
		List<String> empnames=employeeList.stream().map(Employee::getName).collect(toList());
		System.out.println("Employee Names"+empnames);

		//Problem 13: Increase Salary by 10%
		List<Double> incSal =employeeList.stream().map(e->e.getSalary()*1.10).collect(toList());
		System.out.println("Incresed Sala by 10%"+incSal);
		System.out.println();
		System.out.println();
		//Q61. Group Employees by Department
		Map<String,List<Employee>> groupEmp = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment));
		System.out.println("Group By Department "+groupEmp);

		System.out.println();
		System.out.println();
		//Q62. Count Employees in Each Department
		Map<String,Long> countEmp = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
		System.out.println("Count Employees in Each Department"+countEmp);

		System.out.println();
		//Q71. Group Employees by Gender
		Map<String,List<Employee>> grpGender = employeeList.stream().collect(Collectors.groupingBy(Employee::getGender));
		System.out.println("Q71. Group Employees by Gender"+grpGender);
		System.out.println();

		//Q72. Count Male and Female Employees
		Map<String,Long> countMF =employeeList.stream().collect(Collectors.groupingBy(Employee::getGender,Collectors.counting()));
		System.out.println("Q72. Count Male and Female Employees"+countMF);
		System.out.println();

		//Q73. Partition Employees by Gender
		//Map<Boolean, List<Employee>> result =
		//System.out.println(result);

		///✅ 2. Filter Employees with salary > 50000 using Streams
		List<Employee> salemp= employeeList.stream().filter(s->s.getSalary()>25000).collect(toList());
		System.out.println("Salary > 5000"+salemp);


		System.out.println();
		Map<String,Map<String,Long>> countmaleFemalEachDept =
								employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,
										Collectors.groupingBy(Employee::getGender,Collectors.counting())));
		System.out.println("MaleFemale Count in Each Department is :: " +countmaleFemalEachDept);


		System.out.println();
		System.out.println();
		Map<String, List<Employee>> result1 =
				employeeList.stream()
						.collect(Collectors.groupingBy(Employee::getDepartment));

		System.out.println("Orignal Depat "+result1);

        System.out.println();
        Map<String, Map<String, Long>> result =
                employeeList.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.groupingBy(
                                        Employee::getGender,
                                        Collectors.counting()
                                )));

        System.out.println("Count Employees by Department and Gender"+result);

		Map<String,Long> countEmp1= employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
		System.out.println(" sadfads"+countEmp1);
    }


}
