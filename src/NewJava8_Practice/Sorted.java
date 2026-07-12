package NewJava8_Practice;

import emp_operations.Employee;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Sorted {
    public static void main(String[] args) {

        List<emp_operations.Employee> employeeList = new ArrayList<emp_operations.Employee>();

        employeeList.add(new emp_operations.Employee(111, "Jiya Brein", 32, "Female", "HR", 2011, 25000.0));
        employeeList.add(new emp_operations.Employee(122, "Paul Niksui", 25, "Male", "Sales And Marketing", 2015, 13500.0));
        employeeList.add(new emp_operations.Employee(133, "Martin Theron", 29, "Male", "Infrastructure", 2012, 18000.0));
        employeeList.add(new emp_operations.Employee(144, "Murali Gowda", 28, "Female", "Product Development", 2014, 32500.0));
        employeeList.add(new emp_operations.Employee(166, "Iqbal Hussain", 43, "Male", "Security And Transport", 2016, 10500.0));
        employeeList.add(new emp_operations.Employee(177, "Manu Sharma", 35, "Male", "Account And Finance", 2010, 27000.0));
        employeeList.add(new emp_operations.Employee(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0));
        employeeList.add(new Employee(199, "Amelia Zoe", 24, "Female", "IT", 2016, 11500.0));




        //Problem 26: Sort Numbers using assceding Order
        //Only sorted is use for sorting
        List<Integer> list = Arrays.asList(2,1,4,2,3,5,6,7,12,32,4,0,9);



       // System.out.println("Before Sorting "+list);
        List<Integer> sortedlsit = list.stream().sorted().collect(Collectors.toList());
       // System.out.println("After Sorting Sorted List "+sortedlsit);

        //System.out.println("***********");
        //Problem 27: Sort in Descending Order
        //System.out.println();
        //System.out.println("Before Sort"+list);
        List<Integer> descendingOrder = list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        //System.out.println("After Sort in Descding Order"+descendingOrder);
       // System.out.println("***********");

        //Problem 28: Sort Employee by Salary

       // System.out.println();
        System.out.println("Sort Employee by Salary");
        List<Employee> sortSal = employeeList.stream().sorted(Comparator.comparing(Employee::getSalary)).collect(Collectors.toList());

        List<Employee> sor=employeeList.stream().sorted(Comparator.comparing(Employee::getSalary)).toList();

        System.out.println("Sorted By salary "+sortSal);

        //Problem 29: Salary Descending
        System.out.println("Salary By Desc");
        List<Employee> descSal= employeeList.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).collect(Collectors.toList());
        System.out.println("Emp Sal in Desc"+descSal);

        //Problem 30: Sort by Department then Salary
        System.out.println("Sort By despartment then Salary");
        List<Employee> despSal= employeeList.stream().sorted(Comparator.comparing(Employee::getDepartment).thenComparing(Employee::getSalary)).collect(Collectors.toList());
        System.out.println("Sort department then salary"+despSal);
    }
}
