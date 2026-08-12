package emp_operations;


import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.Arrays.asList;

public class EmployeeOperations {
    public static void main(String[] args) {

        List<EmployeeModel> employees = Arrays.asList(

                new EmployeeModel(101, "Rahul", "IT", "Male", 28, 60000),
                new EmployeeModel(102, "Priya", "HR", "Female", 25, 45000),
                new EmployeeModel(103, "Amit", "IT", "Male", 30, 75000),
                new EmployeeModel(104, "Sneha", "Finance", "Female", 27, 65000),
                new EmployeeModel(105, "Rohit", "Admin", "Male", 35, 50000),
                new EmployeeModel(106, "Neha", "IT", "Female", 29, 80000),
                new EmployeeModel(107, "Vikas", "Finance", "Male", 31, 72000),
                new EmployeeModel(108, "Pooja", "HR", "Female", 26, 47000),
                new EmployeeModel(109, "Karan", "Admin", "Male", 33, 55000),
                new EmployeeModel(110, "Anjali", "IT", "Female", 24, 68000)
        );



        // Q61. Group Employees by Department

        Map<String,List<EmployeeModel>> grpDept =
                    employees.stream()
                            .collect(Collectors.groupingBy(EmployeeModel::department));
        System.out.println("Group Department"+grpDept);
        System.out.println();
        //Q62. Count Employees in Each Department
        Map<String,Long> countEmployees = employees.stream()
                .collect(Collectors.groupingBy(EmployeeModel::department,Collectors.counting()));
        System.out.println("Count Employee In Department "+ countEmployees);



    }
}
