//package Three_Hundred_programs;
//
//import javax.lang.model.util.Elements;
//import javax.xml.stream.events.Characters;
//import java.util.*;
//import java.util.concurrent.ConcurrentMap;
//import java.util.function.*;
//import java.util.stream.Collectors;
//import java.util.stream.IntStream;
//import java.util.stream.Stream;
//
//public class Three_Hundred {
//    public static void main(String[] args) {
//
//
//
////        300 Java 8 Program for practice.
////                Author: Momin Mohd Sufiyan
//
//
//
////        Perfect! We'll start Batch 1.
////        Java 8 Interview Coding Handbook
////        Batch 1 (Q1–Q20)
//       // ________________________________________
////        Q1. Find Duplicate Elements in a List
//        List<Integer> list = Arrays.asList(1,2,3,2,4,5,1);
//
//        Set<Integer> set = new HashSet<>();
//
//        List<Integer> duplicates = list.stream()
//                .filter(n -> !set.add(n))
//                .collect(Collectors.toList());
//
//        System.out.println(duplicates);
//
//       // ________________________________________
//  //      Q2. Remove Duplicate Elements
//        List<Integer> list = Arrays.asList(1,2,3,2,4,5,1);
//
//        List<Integer> result = list.stream()
//                .distinct()
//                .collect(Collectors.toList());
//
//        System.out.println(result);
//
//       // ________________________________________
//       // Q3. Find Even Numbers
//        List<Integer> list1 = Arrays.asList(1,2,3,4,5,6);
//
//        list1.stream()
//                .filter(n -> n % 2 == 0)
//                .forEach(System.out::println);
//       // ________________________________________
//       // Q4. Find Odd Numbers
//        List<Integer> list2 = Arrays.asList(1,2,3,4,5,6);
//
//        list2.stream()
//                .filter(n -> n % 2 != 0)
//                .forEach(System.out::println);
//       // ________________________________________
//        Q5. Find Second Highest Number
//        List<Integer> list = Arrays.asList(10,20,30,40,50);
//
//        Integer secondHighest = list.stream()
//                .distinct()
//                .sorted(Comparator.reverseOrder())
//                .skip(1)
//                .findFirst()
//                .orElse(null);
//
//        System.out.println(secondHighest);
//       // ________________________________________
//        Q6. Find Third Highest Number
//        Integer thirdHighest = list.stream()
//                .distinct()
//                .sorted(Comparator.reverseOrder())
//                .skip(2)
//                .findFirst()
//                .orElse(null);
//
//        System.out.println(thirdHighest);
//       // ________________________________________
//        Q7. Find Maximum Number
//        Integer max = list.stream()
//                .max(Integer::compareTo)
//                .orElse(null);
//
//        System.out.println(max);
//       // ________________________________________
//        Q8. Find Minimum Number
//        Integer min = list.stream()
//                .min(Integer::compareTo)
//                .orElse(null);
//
//        System.out.println(min);
//       // ________________________________________
//        Q9. Sort Ascending
//        list.stream()
//                .sorted()
//                .forEach(System.out::println);
//       // ________________________________________
//        Q10. Sort Descending
//        list.stream()
//                .sorted(Comparator.reverseOrder())
//                .forEach(System.out::println);
//       // ________________________________________
//        Q11. Count Even Numbers
//        long count = list.stream()
//                .filter(n -> n % 2 == 0)
//                .count();
//
//        System.out.println(count);
//       // ________________________________________
//        Q12. Count Odd Numbers
//        long count = list.stream()
//                .filter(n -> n % 2 != 0)
//                .count();
//
//        System.out.println(count);
//       // ________________________________________
//        Q13. Square Every Number
//        List<Integer> result = list.stream()
//                .map(n -> n * n)
//                .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q14. Cube Every Number
//        List<Integer> result = list.stream()
//                .map(n -> n * n * n)
//                .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q15. Sum of Numbers
//        int sum = list.stream()
//                .reduce(0, Integer::sum);
//
//        System.out.println(sum);
//       // ________________________________________
//        Q16. Product of Numbers
//        int product = list.stream()
//                .reduce(1, (a,b) -> a*b);
//
//        System.out.println(product);
//       // ________________________________________
//        Q17. Average of Numbers
//        double avg = list.stream()
//                .mapToInt(Integer::intValue)
//                .average()
//                .orElse(0);
//
//        System.out.println(avg);
//       // ________________________________________
//        Q18. Find First Element
//        Integer first = list.stream()
//                .findFirst()
//                .orElse(null);
//
//        System.out.println(first);
//       // ________________________________________
//        Q19. Find Any Element
//        Integer any = list.stream()
//                .findAny()
//                .orElse(null);
//
//        System.out.println(any);
//       // ________________________________________
//        Q20. Check List Contains Even Number
//        boolean result = list.stream()
//                .anyMatch(n -> n % 2 == 0);
//
//        System.out.println(result);
//       // ________________________________________
//        This is the format I'll use for the entire handbook:
//
//
//        Excellent! Here's Java 8 Interview Coding Handbook – Batch 1 (Q21–Q60).
//       // ________________________________________
//        Q21. Check All Numbers are Even
//        List<Integer> list = Arrays.asList(2,4,6,8);
//
//        boolean result = list.stream()
//                .allMatch(n -> n % 2 == 0);
//
//        System.out.println(result);
//       // ________________________________________
//        Q22. Check No Negative Numbers
//        List<Integer> list = Arrays.asList(1,2,3,4);
//
//        boolean result = list.stream()
//                .noneMatch(n -> n < 0);
//
//        System.out.println(result);
//       // ________________________________________
//        Q23. Skip First 3 Elements
//        List<Integer> list = Arrays.asList(1,2,3,4,5,6);
//
//        list.stream()
//                .skip(3)
//                .forEach(System.out::println);
//       // ________________________________________
//        Q24. Print First 3 Elements
//        List<Integer> list = Arrays.asList(1,2,3,4,5,6);
//
//        list.stream()
//                .limit(3)
//                .forEach(System.out::println);
//       // ________________________________________
//        Q25. Reverse Sort
//        List<Integer> list = Arrays.asList(3,6,1,9,2);
//
//        list.stream()
//                .sorted(Comparator.reverseOrder())
//                .forEach(System.out::println);
//       // ________________________________________
//        Q26. Remove Null Values
//        List<String> list = Arrays.asList("Java",null,"Spring",null,"Boot");
//
//        list.stream()
//                .filter(Objects::nonNull)
//                .forEach(System.out::println);
//       // ________________________________________
//        Q27. Convert to Uppercase
//        List<String> list = Arrays.asList("java","spring","boot");
//
//        List<String> result = list.stream()
//                .map(String::toUpperCase)
//                .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q28. Convert to Lowercase
//        List<String> list = Arrays.asList("JAVA","SPRING","BOOT");
//
//        List<String> result = list.stream()
//                .map(String::toLowerCase)
//                .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q29. Find Strings Starting with A
//        List<String> list = Arrays.asList("Apple","Ball","Ant","Cat");
//
//        list.stream()
//                .filter(s -> s.startsWith("A"))
//                .forEach(System.out::println);
//       // ________________________________________
//        Q30. Find Strings Ending with a
//        List<String> list = Arrays.asList("Java","Spring","Scala","Boot");
//
//        list.stream()
//                .filter(s -> s.endsWith("a"))
//                .forEach(System.out::println);
//       // ________________________________________
//        Q31. Find Strings Longer than 5 Characters
//        List<String> list = Arrays.asList("Java","Microservices","Kafka","Spring");
//
//        list.stream()
//                .filter(s -> s.length() > 5)
//                .forEach(System.out::println);
//       // ________________________________________
//        Q32. Sort Strings Alphabetically
//        List<String> list = Arrays.asList("Banana","Apple","Orange");
//
//        list.stream()
//                .sorted()
//                .forEach(System.out::println);
//       // ________________________________________
//        Q33. Sort Strings by Length
//        List<String> list = Arrays.asList("Java","Spring","Microservices");
//
//        list.stream()
//                .sorted(Comparator.comparing(String::length))
//                .forEach(System.out::println);
//       // ________________________________________
//        Q34. Join Strings
//        List<String> list = Arrays.asList("Java","Spring","Boot");
//
//        String result = list.stream()
//                .collect(Collectors.joining(","));
//
//        System.out.println(result);
//       // ________________________________________
//        Q35. Count Strings
//        List<String> list = Arrays.asList("Java","Spring","Boot");
//
//        long count = list.stream().count();
//
//        System.out.println(count);
//       // ________________________________________
//        Q36. Find Longest String
//        List<String> list = Arrays.asList("Java","Spring","Microservices");
//
//        String longest = list.stream()
//                .max(Comparator.comparing(String::length))
//                .orElse("");
//
//        System.out.println(longest);
//       // ________________________________________
//        Q37. Find Shortest String
//        List<String> list = Arrays.asList("Java","Spring","Microservices");
//
//        String shortest = list.stream()
//                .min(Comparator.comparing(String::length))
//                .orElse("");
//
//        System.out.println(shortest);
//       // ________________________________________
//        Q38. Reverse Every String
//        List<String> list = Arrays.asList("Java","Spring");
//
//        List<String> result = list.stream()
//                .map(s -> new StringBuilder(s).reverse().toString())
//                .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q39. Remove Empty Strings
//        List<String> list = Arrays.asList("Java","","Spring","","Boot");
//
//        list.stream()
//                .filter(s -> !s.isEmpty())
//                .forEach(System.out::println);
//       // ________________________________________
//        Q40. Find Duplicate Strings
//        List<String> list = Arrays.asList("Java","Spring","Java","Kafka");
//
//        Set<String> set = new HashSet<>();
//
//        list.stream()
//                .filter(s -> !set.add(s))
//                .forEach(System.out::println);
//       // ________________________________________
//        Q41. Remove Duplicate Strings
//        List<String> list = Arrays.asList("Java","Spring","Java","Kafka");
//
//        list.stream()
//                .distinct()
//                .forEach(System.out::println);
//       // ________________________________________
//        Q42. Count Frequency of Elements
//        List<String> list = Arrays.asList("Java","Spring","Java","Kafka");
//
//        Map<String,Long> map = list.stream()
//                .collect(Collectors.groupingBy(
//                        Function.identity(),
//                        Collectors.counting()));
//
//        System.out.println(map);
//       // ________________________________________
//        Q43. Group Strings by Length
//        List<String> list = Arrays.asList("Java","Spring","Boot");
//
//        Map<Integer,List<String>> map = list.stream()
//                .collect(Collectors.groupingBy(String::length));
//
//        System.out.println(map);
//       // ________________________________________
//        Q44. Flatten List of Lists
//        List<List<Integer>> list = Arrays.asList(
//                Arrays.asList(1,2),
//                Arrays.asList(3,4),
//                Arrays.asList(5,6));
//
//        List<Integer> result = list.stream()
//                .flatMap(Collection::stream)
//                .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q45. Find Common Elements
//        List<Integer> list1 = Arrays.asList(1,2,3,4);
//        List<Integer> list2 = Arrays.asList(3,4,5,6);
//
//        list1.stream()
//                .filter(list2::contains)
//                .forEach(System.out::println);
//       // ________________________________________
//        Q46. Merge Two Lists
//        List<Integer> list1 = Arrays.asList(1,2,3);
//        List<Integer> list2 = Arrays.asList(4,5,6);
//
//        List<Integer> result = Stream.concat(
//                        list1.stream(),
//                        list2.stream())
//                .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q47. Convert List to Set
//        List<Integer> list = Arrays.asList(1,2,3,2,1);
//
//        Set<Integer> set = list.stream()
//                .collect(Collectors.toSet());
//
//        System.out.println(set);
//       // ________________________________________
//        Q48. Convert Set to List
//        Set<Integer> set = new HashSet<>(Arrays.asList(1,2,3));
//
//        List<Integer> list = set.stream()
//                .collect(Collectors.toList());
//
//        System.out.println(list);
//       // ________________________________________
//        Q49. Convert List<Integer> to List<String>
//        List<Integer> list = Arrays.asList(1,2,3);
//
//        List<String> result = list.stream()
//                .map(String::valueOf)
//                .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q50. Convert String to Character List
//        String s = "JAVA";
//
//        List<Character> result = s.chars()
//                .mapToObj(c -> (char)c)
//                .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q51. Find First Non-Repeated Character
//        String str = "swiss";
//
//        Character ch = str.chars()
//                .mapToObj(c -> (char)c)
//                .collect(Collectors.groupingBy(
//                        Function.identity(),
//                        LinkedHashMap::new,
//                        Collectors.counting()))
//                .entrySet()
//                .stream()
//                .filter(e -> e.getValue() == 1)
//                .map(Map.Entry::getKey)
//                .findFirst()
//                .orElse(null);
//
//        System.out.println(ch);
//       // ________________________________________
//        Q52. Find First Repeated Character
//        String str = "programming";
//
//        Set<Character> set = new HashSet<>();
//
//        Character result = str.chars()
//                .mapToObj(c -> (char)c)
//                .filter(c -> !set.add(c))
//                .findFirst()
//                .orElse(null);
//
//        System.out.println(result);
//       // ________________________________________
//        Q53. Count Vowels
//        String str = "Java Stream API";
//
//        long count = str.toLowerCase()
//                .chars()
//                .filter(c -> "aeiou".indexOf(c) != -1)
//                .count();
//
//        System.out.println(count);
//       // ________________________________________
//        Q54. Reverse String
//        String str = "Java";
//
//        String result = new StringBuilder(str)
//                .reverse()
//                .toString();
//
//        System.out.println(result);
//       // ________________________________________
//        Q55. Check Palindrome
//        String str = "madam";
//
//        boolean result = str.equals(
//                new StringBuilder(str).reverse().toString());
//
//        System.out.println(result);
//       // ________________________________________
//        Q56. Find Duplicate Characters
//        String str = "programming";
//
//        Set<Character> set = new HashSet<>();
//
//        str.chars()
//                .mapToObj(c -> (char)c)
//                .filter(c -> !set.add(c))
//                .forEach(System.out::println);
//       // ________________________________________
//        Q57. Remove Duplicate Characters
//        String str = "programming";
//
//        String result = str.chars()
//                .distinct()
//                .mapToObj(c -> String.valueOf((char)c))
//                .collect(Collectors.joining());
//
//        System.out.println(result);
//       // ________________________________________
//        Q58. Sort Characters
//        String str = "dcba";
//
//        String result = str.chars()
//                .sorted()
//                .mapToObj(c -> String.valueOf((char)c))
//                .collect(Collectors.joining());
//
//        System.out.println(result);
//       // ________________________________________
//        Q59. Count Words
//        String sentence = "Java Stream API";
//
//        long count = Arrays.stream(sentence.split(" "))
//                .count();
//
//        System.out.println(count);
//       // ________________________________________
//        Q60. Split Sentence into Words
//        String sentence = "Java Stream API";
//
//        Arrays.stream(sentence.split(" "))
//                .forEach(System.out::println);
//       // ________________________________________
//        The next batch (Q61–Q100) will focus on Employee interview programs, including:
//•	Group by department
//•	Highest salary
//•	Second highest salary
//•	Count employees by department
//•	Group by gender
//•	Sort by salary/age
//•	Map conversions
//•	groupingBy()
//•	partitioningBy()
//•	collectingAndThen()
//•	toMap()
//•	and other interview favorites.
//
//
//        Java 8 Interview Coding Handbook
//        Batch 2 (Q61–Q80) – Employee Programs
//        Employee Class
//        Use this class for all the below questions.
//        class Employee {
//
//            private int id;
//            private String name;
//            private String department;
//            private String gender;
//            private int age;
//            private double salary;
//
//            // Constructor
//            // Getters
//            // Setters
//        }
//       // ________________________________________
//        Q61. Group Employees by Department
//        Map<String, List<Employee>> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(Employee::getDepartment));
//
//        System.out.println(result);
//       // ________________________________________
//        Q62. Count Employees in Each Department
//        Map<String, Long> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.counting()));
//
//        System.out.println(result);
//       // ________________________________________
//        Q63. Find Highest Salary Employee
//        Employee emp = employees.stream()
//                .max(Comparator.comparing(Employee::getSalary))
//                .orElse(null);
//
//        System.out.println(emp);
//       // ________________________________________
//        Q64. Find Lowest Salary Employee
//        Employee emp = employees.stream()
//                .min(Comparator.comparing(Employee::getSalary))
//                .orElse(null);
//
//        System.out.println(emp);
//       // ________________________________________
//        Q65. Find Second Highest Salary Employee
//        Employee emp =
//                employees.stream()
//                        .sorted(Comparator.comparing(Employee::getSalary).reversed())
//                        .skip(1)
//                        .findFirst()
//                        .orElse(null);
//
//        System.out.println(emp);
//       // ________________________________________
//        Q66. Find Third Highest Salary Employee
//        Employee emp =
//                employees.stream()
//                        .sorted(Comparator.comparing(Employee::getSalary).reversed())
//                        .skip(2)
//                        .findFirst()
//                        .orElse(null);
//
//        System.out.println(emp);
//       // ________________________________________
//        Q67. Find Highest Salary in Each Department
//        Map<String, Optional<Employee>> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.maxBy(
//                                        Comparator.comparing(Employee::getSalary))));
//
//        System.out.println(result);
//       // ________________________________________
//        Q68. Find Lowest Salary in Each Department
//        Map<String, Optional<Employee>> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.minBy(
//                                        Comparator.comparing(Employee::getSalary))));
//
//        System.out.println(result);
//       // ________________________________________
//        Q69. Average Salary by Department
//        Map<String, Double> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.averagingDouble(Employee::getSalary)));
//
//        System.out.println(result);
//       // ________________________________________
//        Q70. Total Salary by Department
//        Map<String, Double> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.summingDouble(Employee::getSalary)));
//
//        System.out.println(result);
//       // ________________________________________
//        Q71. Group Employees by Gender
//        Map<String, List<Employee>> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(Employee::getGender));
//
//        System.out.println(result);
//       // ________________________________________
//        Q72. Count Male and Female Employees
//        Map<String, Long> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getGender,
//                                Collectors.counting()));
//
//        System.out.println(result);
//       // ________________________________________
//        Q73. Partition Employees by Gender
//        Map<Boolean, List<Employee>> result =
//                employees.stream()
//                        .collect(Collectors.partitioningBy(
//                                e -> e.getGender().equalsIgnoreCase("Male")));
//
//        System.out.println(result);
//       // ________________________________________
//        Q74. Partition Employees by Salary > 50000
//        Map<Boolean, List<Employee>> result =
//                employees.stream()
//                        .collect(Collectors.partitioningBy(
//                                e -> e.getSalary() > 50000));
//
//        System.out.println(result);
//       // ________________________________________
//        Q75. Sort Employees by Salary Ascending
//        employees.stream()
//                .sorted(Comparator.comparing(Employee::getSalary))
//                .forEach(System.out::println);
//       // ________________________________________
//        Q76. Sort Employees by Salary Descending
//        employees.stream()
//                .sorted(Comparator.comparing(Employee::getSalary).reversed())
//                .forEach(System.out::println);
//       // ________________________________________
//        Q77. Sort Employees by Age Ascending
//        employees.stream()
//                .sorted(Comparator.comparing(Employee::getAge))
//                .forEach(System.out::println);
//       // ________________________________________
//        Q78. Sort Employees by Age Descending
//        employees.stream()
//                .sorted(Comparator.comparing(Employee::getAge).reversed())
//                .forEach(System.out::println);
//       // ________________________________________
//        Q79. Sort by Department then Salary
//        employees.stream()
//                .sorted(
//                        Comparator.comparing(Employee::getDepartment)
//                                .thenComparing(Employee::getSalary))
//                .forEach(System.out::println);
//       // ________________________________________
//        Q80. Department → Employees Sorted by Age Descending
//        Map<String, List<Employee>> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.collectingAndThen(
//                                        Collectors.toList(),
//                                        list -> list.stream()
//                                                .sorted(
//                                                        Comparator.comparing(Employee::getAge)
//                                                                .reversed())
//                                                .collect(Collectors.toList())
//                                )));
//
//        System.out.println(result);
//        These are among the most frequently asked Java 8 stream interview questions for experienced Java developers.
//                Batch 2 (Q81–Q100) – Advanced Employee Programs
//               // ________________________________________
//        Q81. Department → Employee Names
//        Map<String, List<String>> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.mapping(
//                                        Employee::getName,
//                                        Collectors.toList()
//                                )));
//
//        System.out.println(result);
//       // ________________________________________
//        Q82. Department → Salaries
//        Map<String, List<Double>> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.mapping(
//                                        Employee::getSalary,
//                                        Collectors.toList()
//                                )));
//
//        System.out.println(result);
//       // ________________________________________
//        Q83. Employee ID → Employee Map
//        Map<Integer, Employee> result =
//                employees.stream()
//                        .collect(Collectors.toMap(
//                                Employee::getId,
//                                Function.identity()
//                        ));
//
//        System.out.println(result);
//       // ________________________________________
//        Q84. Employee Name → Salary Map
//        Map<String, Double> result =
//                employees.stream()
//                        .collect(Collectors.toMap(
//                                Employee::getName,
//                                Employee::getSalary
//                        ));
//
//        System.out.println(result);
//       // ________________________________________
//        Q85. Employee Name → Department Map
//        Map<String, String> result =
//                employees.stream()
//                        .collect(Collectors.toMap(
//                                Employee::getName,
//                                Employee::getDepartment
//                        ));
//
//        System.out.println(result);
//       // ________________________________________
//        Q86. Find Oldest Employee
//        Employee emp =
//                employees.stream()
//                        .max(Comparator.comparing(Employee::getAge))
//                        .orElse(null);
//
//        System.out.println(emp);
//       // ________________________________________
//        Q87. Find Youngest Employee
//        Employee emp =
//                employees.stream()
//                        .min(Comparator.comparing(Employee::getAge))
//                        .orElse(null);
//
//        System.out.println(emp);
//       // ________________________________________
//        Q88. Find Oldest Employee in Each Department
//        Map<String, Optional<Employee>> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.maxBy(
//                                        Comparator.comparing(Employee::getAge)
//                                )));
//
//        System.out.println(result);
//       // ________________________________________
//        Q89. Find Youngest Employee in Each Department
//        Map<String, Optional<Employee>> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.minBy(
//                                        Comparator.comparing(Employee::getAge)
//                                )));
//
//        System.out.println(result);
//       // ________________________________________
//        Q90. Count Employees by Department and Gender
//        Map<String, Map<String, Long>> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.groupingBy(
//                                        Employee::getGender,
//                                        Collectors.counting()
//                                )));
//
//        System.out.println(result);
//       // ________________________________________
//        Q91. Average Age by Department
//        Map<String, Double> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.averagingInt(Employee::getAge)
//                        ));
//
//        System.out.println(result);
//       // ________________________________________
//        Q92. Total Age by Department
//        Map<String, Integer> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.summingInt(Employee::getAge)
//                        ));
//
//        System.out.println(result);
//       // ________________________________________
//        Q93. Employee Names Joined by Comma
//        String result =
//                employees.stream()
//                        .map(Employee::getName)
//                        .collect(Collectors.joining(", "));
//
//        System.out.println(result);
//       // ________________________________________
//        Q94. Employee Names Joined with Prefix and Suffix
//        String result =
//                employees.stream()
//                        .map(Employee::getName)
//                        .collect(Collectors.joining(
//                                ", ",
//                                "[",
//                                "]"
//                        ));
//
//        System.out.println(result);
//       // ________________________________________
//        Q95. Salary Statistics
//        DoubleSummaryStatistics stats =
//                employees.stream()
//                        .collect(Collectors.summarizingDouble(
//                                Employee::getSalary
//                        ));
//
//        System.out.println(stats);
//       // ________________________________________
//        Q96. Age Statistics
//        IntSummaryStatistics stats =
//                employees.stream()
//                        .collect(Collectors.summarizingInt(
//                                Employee::getAge
//                        ));
//
//        System.out.println(stats);
//       // ________________________________________
//        Q97. Distinct Departments
//        List<String> result =
//                employees.stream()
//                        .map(Employee::getDepartment)
//                        .distinct()
//                        .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q98. Department with Maximum Employees
//        Map.Entry<String, Long> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.counting()
//                        ))
//                        .entrySet()
//                        .stream()
//                        .max(Map.Entry.comparingByValue())
//                        .orElse(null);
//
//        System.out.println(result);
//       // ________________________________________
//        Q99. Department with Highest Average Salary
//        Map.Entry<String, Double> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.averagingDouble(Employee::getSalary)
//                        ))
//                        .entrySet()
//                        .stream()
//                        .max(Map.Entry.comparingByValue())
//                        .orElse(null);
//
//        System.out.println(result);
//       // ________________________________________
//        Q100. Convert Employee List to TreeMap Sorted by ID
//        Map<Integer, Employee> result =
//                employees.stream()
//                        .collect(Collectors.toMap(
//                                Employee::getId,
//                                Function.identity(),
//                                (a, b) -> a,
//                                TreeMap::new
//                        ));
//
//        System.out.println(result);
//✅ Q1–Q100 completed.
//        Batch 3 (Q101–Q130) – Optional & Functional Interfaces
//               // ________________________________________
//        Q101. Filter Non-Null Values Using Optional
//        List<String> list = Arrays.asList("Java", null, "Spring", null, "Kafka");
//
//        list.stream()
//                .map(Optional::ofNullable)
//                .filter(Optional::isPresent)
//                .map(Optional::get)
//                .forEach(System.out::println);
//       // ________________________________________
//        Q102. Get Value Using Optional
//        Optional<String> name = Optional.of("Java");
//
//        System.out.println(name.get());
//       // ________________________________________
//        Q103. Use orElse()
//        String value = Optional.ofNullable(null)
//                .orElse("Default");
//
//        System.out.println(value);
//       // ________________________________________
//        Q104. Use orElseGet()
//        String value = Optional.ofNullable(null)
//                .orElseGet(() -> "Generated");
//
//        System.out.println(value);
//       // ________________________________________
//        Q105. Use orElseThrow()
//        String value = Optional.ofNullable("Java")
//                .orElseThrow(() -> new RuntimeException("Not Found"));
//
//        System.out.println(value);
//       // ________________________________________
//        Q106. Optional map()
//        Optional<String> name = Optional.of("java");
//
//        String result = name
//                .map(String::toUpperCase)
//                .orElse("");
//
//        System.out.println(result);
//       // ________________________________________
//        Q107. Optional filter()
//        Optional<String> name = Optional.of("Java");
//
//        name.filter(s -> s.startsWith("J"))
//                .ifPresent(System.out::println);
//       // ________________________________________
//        Q108. Check Optional is Present
//        Optional<String> name = Optional.of("Spring");
//
//        System.out.println(name.isPresent());
//       // ________________________________________
//        Q109. ifPresent()
//        Optional<String> name = Optional.of("Kafka");
//
//        name.ifPresent(System.out::println);
//       // ________________________________________
//        Q110. Optional Stream
//        Optional<String> value = Optional.of("Java");
//
//        value.stream()
//                .forEach(System.out::println);
//       // ________________________________________
//                Predicate
//       // ________________________________________
//        Q111. Predicate - Even Number
//        Predicate<Integer> even = n -> n % 2 == 0;
//
//        System.out.println(even.test(10));
//       // ________________________________________
//        Q112. Filter Using Predicate
//        Predicate<Integer> even = n -> n % 2 == 0;
//
//        Arrays.asList(1,2,3,4,5,6)
//                .stream()
//                .filter(even)
//                .forEach(System.out::println);
//       // ________________________________________
//        Q113. Predicate AND
//        Predicate<Integer> even = n -> n % 2 == 0;
//        Predicate<Integer> greater = n -> n > 5;
//
//        Arrays.asList(1,2,6,8,10)
//                .stream()
//                .filter(even.and(greater))
//                .forEach(System.out::println);
//       // ________________________________________
//        Q114. Predicate OR
//        Predicate<Integer> even = n -> n % 2 == 0;
//        Predicate<Integer> greater = n -> n > 8;
//
//        Arrays.asList(1,2,3,4,9)
//                .stream()
//                .filter(even.or(greater))
//                .forEach(System.out::println);
//       // ________________________________________
//        Q115. Predicate Negate
//        Predicate<Integer> even = n -> n % 2 == 0;
//
//        Arrays.asList(1,2,3,4,5)
//                .stream()
//                .filter(even.negate())
//                .forEach(System.out::println);
//       // ________________________________________
//                Function
//       // ________________________________________
//        Q116. Function Square
//        Function<Integer,Integer> square = n -> n*n;
//
//        System.out.println(square.apply(10));
//       // ________________________________________
//        Q117. Convert to Uppercase
//        Function<String,String> upper = String::toUpperCase;
//
//        System.out.println(upper.apply("java"));
//       // ________________________________________
//        Q118. Function Compose
//        Function<Integer,Integer> multiply = n -> n*2;
//        Function<Integer,Integer> square = n -> n*n;
//
//        System.out.println(square.compose(multiply).apply(5));
//       // ________________________________________
//        Q119. Function andThen
//        Function<Integer,Integer> square = n -> n*n;
//        Function<Integer,Integer> multiply = n -> n*2;
//
//        System.out.println(square.andThen(multiply).apply(5));
//       // ________________________________________
//        Q120. Function Identity
//        List<String> list = Arrays.asList("Java","Spring");
//
//        Map<String,String> map = list.stream()
//                .collect(Collectors.toMap(
//                        Function.identity(),
//                        Function.identity()
//                ));
//
//        System.out.println(map);
//       // ________________________________________
//        Consumer
//       // ________________________________________
//        Q121. Consumer Print
//        Consumer<String> consumer = System.out::println;
//
//        consumer.accept("Java");
//       // ________________________________________
//        Q122. Consumer on List
//        Consumer<Integer> print = System.out::println;
//
//        Arrays.asList(1,2,3,4)
//                .forEach(print);
//       // ________________________________________
//        Q123. Consumer andThen
//        Consumer<String> c1 = s -> System.out.println(s.toUpperCase());
//        Consumer<String> c2 = s -> System.out.println(s.length());
//
//        c1.andThen(c2).accept("java");
//       // ________________________________________
//        Supplier
//       // ________________________________________
//        Q124. Supplier String
//        Supplier<String> supplier = () -> "Java";
//
//        System.out.println(supplier.get());
//       // ________________________________________
//        Q125. Supplier Random Number
//        Supplier<Integer> supplier =
//                () -> new Random().nextInt(100);
//
//        System.out.println(supplier.get());
//       // ________________________________________
//        UnaryOperator
//       // ________________________________________
//        Q126. Square Number
//        UnaryOperator<Integer> square = n -> n*n;
//
//        System.out.println(square.apply(6));
//       // ________________________________________
//        Q127. Uppercase String
//        UnaryOperator<String> upper = String::toUpperCase;
//
//        System.out.println(upper.apply("spring"));
//       // ________________________________________
//        BinaryOperator
//       // ________________________________________
//        Q128. Add Numbers
//        BinaryOperator<Integer> add =
//                (a,b) -> a+b;
//
//        System.out.println(add.apply(10,20));
//       // ________________________________________
//        Q129. Maximum Number
//        BinaryOperator<Integer> max =
//                BinaryOperator.maxBy(Integer::compareTo);
//
//        System.out.println(max.apply(20,30));
//       // ________________________________________
//        Q130. Minimum Number
//        BinaryOperator<Integer> min =
//                BinaryOperator.minBy(Integer::compareTo);
//
//        System.out.println(min.apply(20,30));
//       // ________________________________________
//✅ Completed: Q101–Q130
//        Great! Continuing from where we left off.
//                Java 8 Interview Coding Handbook
//        Batch 4 (Q151–Q170) – Advanced Collectors & Streams
//               // ________________________________________
//        Q151. Group Employees by Age
//        Map<Integer, List<Employee>> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(Employee::getAge));
//
//        System.out.println(result);
//       // ________________________________________
//        Q152. Count Employees by Age
//        Map<Integer, Long> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getAge,
//                                Collectors.counting()));
//
//        System.out.println(result);
//       // ________________________________________
//        Q153. Department → Set of Employee Names
//        Map<String, Set<String>> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.mapping(
//                                        Employee::getName,
//                                        Collectors.toSet())));
//
//        System.out.println(result);
//       // ________________________________________
//        Q154. Department → Employee Count
//        Map<String, Integer> result =
//                employees.stream()
//                        .collect(Collectors.toMap(
//                                Employee::getDepartment,
//                                e -> 1,
//                                Integer::sum));
//
//        System.out.println(result);
//       // ________________________________________
//        Q155. Department → Total Salary
//        Map<String, Double> result =
//                employees.stream()
//                        .collect(Collectors.toMap(
//                                Employee::getDepartment,
//                                Employee::getSalary,
//                                Double::sum));
//
//        System.out.println(result);
//       // ________________________________________
//        Q156. Employee Names Sorted
//        List<String> result =
//                employees.stream()
//                        .map(Employee::getName)
//                        .sorted()
//                        .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q157. Employee Names Reverse Sorted
//        List<String> result =
//                employees.stream()
//                        .map(Employee::getName)
//                        .sorted(Comparator.reverseOrder())
//                        .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q158. Distinct Employee Names
//        List<String> result =
//                employees.stream()
//                        .map(Employee::getName)
//                        .distinct()
//                        .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q159. Employees Age Greater Than 30
//        List<Employee> result =
//                employees.stream()
//                        .filter(e -> e.getAge() > 30)
//                        .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q160. Employees Salary Greater Than 50000
//        List<Employee> result =
//                employees.stream()
//                        .filter(e -> e.getSalary() > 50000)
//                        .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q161. Employees Sorted by Name
//        employees.stream()
//                .sorted(Comparator.comparing(Employee::getName))
//                .forEach(System.out::println);
//       // ________________________________________
//        Q162. Employees Sorted by Department
//        employees.stream()
//                .sorted(Comparator.comparing(Employee::getDepartment))
//                .forEach(System.out::println);
//       // ________________________________________
//        Q163. Sort by Department then Age
//        employees.stream()
//                .sorted(
//                        Comparator.comparing(Employee::getDepartment)
//                                .thenComparing(Employee::getAge))
//                .forEach(System.out::println);
//       // ________________________________________
//        Q164. Sort by Salary then Name
//        employees.stream()
//                .sorted(
//                        Comparator.comparing(Employee::getSalary)
//                                .thenComparing(Employee::getName))
//                .forEach(System.out::println);
//       // ________________________________________
//        Q165. Find Employee by Name
//        Employee emp =
//                employees.stream()
//                        .filter(e -> e.getName().equals("John"))
//                        .findFirst()
//                        .orElse(null);
//
//        System.out.println(emp);
//       // ________________________________________
//        Q166. Check Employee Exists
//        boolean result =
//                employees.stream()
//                        .anyMatch(e -> e.getId() == 101);
//
//        System.out.println(result);
//       // ________________________________________
//        Q167. Check All Employees Salary > 10000
//        boolean result =
//                employees.stream()
//                        .allMatch(e -> e.getSalary() > 10000);
//
//        System.out.println(result);
//       // ________________________________________
//        Q168. Check No Employee Age Below 18
//        boolean result =
//                employees.stream()
//                        .noneMatch(e -> e.getAge() < 18);
//
//        System.out.println(result);
//       // ________________________________________
//        Q169. First Employee
//        Employee emp =
//                employees.stream()
//                        .findFirst()
//                        .orElse(null);
//
//        System.out.println(emp);
//       // ________________________________________
//        Q170. Any Employee
//        Employee emp =
//                employees.stream()
//                        .findAny()
//                        .orElse(null);
//
//        System.out.println(emp);
//       // ________________________________________
//✅ Completed: Q1–Q170
//        Java 8 Interview Coding Handbook
//        Batch 7 (Q211–Q220)
//       // ________________________________________
//        Q211. Convert Employee List to ConcurrentMap
//        ConcurrentMap<Integer, Employee> result =
//                employees.stream()
//                        .collect(Collectors.toConcurrentMap(
//                                Employee::getId,
//                                Function.identity()
//                        ));
//
//        System.out.println(result);
//       // ________________________________________
//        Q212. Group Employees Using groupingByConcurrent()
//        ConcurrentMap<String, List<Employee>> result =
//                employees.parallelStream()
//                        .collect(Collectors.groupingByConcurrent(
//                                Employee::getDepartment));
//
//        System.out.println(result);
//       // ________________________________________
//        Q213. Parallel Stream Example
//        employees.parallelStream()
//                .map(Employee::getName)
//                .forEach(System.out::println);
//       // ________________________________________
//        Q214. Sequential Stream Example
//        employees.stream()
//                .map(Employee::getName)
//                .forEach(System.out::println);
//       // ________________________________________
//        Q215. Stream Builder Example
//        Stream<String> stream = Stream.<String>builder()
//                .add("Java")
//                .add("Spring")
//                .add("Kafka")
//                .build();
//
//        stream.forEach(System.out::println);
//       // ________________________________________
//        Q216. Generate Infinite Stream
//        Stream.generate(() -> "Java")
//                .limit(5)
//                .forEach(System.out::println);
//       // ________________________________________
//        Q217. Iterate Using Stream.iterate()
//        Stream.iterate(1, n -> n + 1)
//                .limit(10)
//                .forEach(System.out::println);
//       // ________________________________________
//        Q218. Sum Using IntStream
//        int sum = IntStream.rangeClosed(1, 10)
//                .sum();
//
//        System.out.println(sum);
//       // ________________________________________
//        Q219. Find Maximum Using IntStream
//        int max = IntStream.of(10, 20, 5, 30, 15)
//                .max()
//                .orElse(0);
//
//        System.out.println(max);
//       // ________________________________________
//        Q220. Find Average Using IntStream
//        double avg = IntStream.of(10, 20, 30, 40, 50)
//                .average()
//                .orElse(0);
//
//        System.out.println(avg);
//       // ________________________________________
//✅ Completed: Q1–Q220
//        From Q221 onwards, the focus can shift to more advanced interview-style problems such as:
//        Java 8 Interview Coding Handbook
//        Batch 8 (Q221–Q240) – String Interview Programs
//               // ________________________________________
//        Q221. Count Characters in a String
//        String str = "java";
//
//        long count = str.chars().count();
//
//        System.out.println(count);
//       // ________________________________________
//        Q222. Count Occurrence of Each Character
//        String str = "programming";
//
//        Map<Character, Long> result =
//                str.chars()
//                        .mapToObj(c -> (char) c)
//                        .collect(Collectors.groupingBy(
//                                Function.identity(),
//                                LinkedHashMap::new,
//                                Collectors.counting()));
//
//        System.out.println(result);
//       // ________________________________________
//        Q223. Find Duplicate Characters
//        String str = "programming";
//
//        Set<Character> set = new HashSet<>();
//
//        List<Character> result =
//                str.chars()
//                        .mapToObj(c -> (char)c)
//                        .filter(ch -> !set.add(ch))
//                        .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q224. Find Unique Characters
//        String str = "programming";
//
//        List<Character> result =
//                str.chars()
//                        .mapToObj(c -> (char)c)
//                        .collect(Collectors.groupingBy(
//                                Function.identity(),
//                                Collectors.counting()))
//                        .entrySet()
//                        .stream()
//                        .filter(e -> e.getValue()==1)
//                        .map(Map.Entry::getKey)
//                        .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q225. Find First Non-Repeating Character
//        String str="swiss";
//
//        Character ch =
//                str.chars()
//                        .mapToObj(c->(char)c)
//                        .collect(Collectors.groupingBy(
//                                Function.identity(),
//                                LinkedHashMap::new,
//                                Collectors.counting()))
//                        .entrySet()
//                        .stream()
//                        .filter(e->e.getValue()==1)
//                        .map(Map.Entry::getKey)
//                        .findFirst()
//                        .orElse(null);
//
//        System.out.println(ch);
//       // ________________________________________
//        Q226. Find First Repeating Character
//        String str="programming";
//
//        Set<Character> set=new HashSet<>();
//
//        Character ch=
//                str.chars()
//                        .mapToObj(c->(char)c)
//                        .filter(c->!set.add(c))
//                        .findFirst()
//                        .orElse(null);
//
//        System.out.println(ch);
//       // ________________________________________
//        Q227. Reverse Words
//        String str="Java Stream API";
//
//        String result=
//                Arrays.stream(str.split(" "))
//                        .reverse()
//                        .collect(Collectors.joining(" "));
//       // ________________________________________
//        Q228. Sort Characters
//        String str="dcba";
//
//        String result=
//                str.chars()
//                        .sorted()
//                        .mapToObj(c->String.valueOf((char)c))
//                        .collect(Collectors.joining());
//
//        System.out.println(result);
//       // ________________________________________
//        Q229. Remove Duplicate Characters
//        String str="programming";
//
//        String result=
//                str.chars()
//                        .distinct()
//                        .mapToObj(c->String.valueOf((char)c))
//                        .collect(Collectors.joining());
//
//        System.out.println(result);
//       // ________________________________________
//        Q230. Check Anagram
//        String s1="listen";
//        String s2="silent";
//
//        boolean result=
//                s1.chars().sorted().boxed().collect(Collectors.toList())
//                        .equals(
//                                s2.chars().sorted().boxed().collect(Collectors.toList())
//                        );
//
//        System.out.println(result);
//       // ________________________________________
//        Q231. Count Vowels
//        String str="Java Stream API";
//
//        long count=
//                str.toLowerCase()
//                        .chars()
//                        .filter(c->"aeiou".indexOf(c)!=-1)
//                        .count();
//
//        System.out.println(count);
//       // ________________________________________
//        Q232. Count Consonants
//        String str="Java";
//
//        long count=
//                str.toLowerCase()
//                        .chars()
//                        .filter(Character::isLetter)
//                        .filter(c->"aeiou".indexOf(c)==-1)
//                        .count();
//
//        System.out.println(count);
//       // ________________________________________
//        Q233. Remove Spaces
//        String str="Java Stream API";
//
//        String result=
//                str.replace(" ","");
//
//        System.out.println(result);
//       // ________________________________________
//        Q234. Replace Spaces with Hyphen
//        String str="Java Stream API";
//
//        System.out.println(
//                str.replace(" ","-")
//        );
//       // ________________________________________
//        Q235. Convert String to List
//        String str="JAVA";
//
//        List<Character> list=
//                str.chars()
//                        .mapToObj(c->(char)c)
//                        .collect(Collectors.toList());
//
//        System.out.println(list);
//       // ________________________________________
//        Q236. Convert List to String
//        List<String> list=
//                Arrays.asList("Java","Spring","Kafka");
//
//        String result=
//                list.stream()
//                        .collect(Collectors.joining(","));
//
//        System.out.println(result);
//       // ________________________________________
//        Q237. Check Palindrome
//        String str="madam";
//
//        boolean result=
//                str.equals(
//                        new StringBuilder(str)
//                                .reverse()
//                                .toString());
//
//        System.out.println(result);
//       // ________________________________________
//        Q238. Reverse String
//        String str="Java";
//
//        String result=
//                new StringBuilder(str)
//                        .reverse()
//                        .toString();
//
//        System.out.println(result);
//       // ________________________________________
//        Q239. Find Longest Word
//        String str="Java Stream Microservices";
//
//        String word=
//                Arrays.stream(str.split(" "))
//                        .max(Comparator.comparing(String::length))
//                        .orElse("");
//
//        System.out.println(word);
//       // ________________________________________
//        Q240. Find Shortest Word
//        String str="Java Stream Microservices";
//
//        String word=
//                Arrays.stream(str.split(" "))
//                        .min(Comparator.comparing(String::length))
//                        .orElse("");
//
//        System.out.println(word);
//        Note: There is a small issue in Q227: Stream does not have a .reverse() method. A correct Java 8 solution would be:
//        String str = "Java Stream API";
//
//        List<String> words = Arrays.asList(str.split(" "));
//        Collections.reverse(words);
//
//        String result = String.join(" ", words);
//
//        System.out.println(result);
//        This corrected version is valid Java 8.
//        Great—we're at the final batch.
//        Java 8 Interview Coding Handbook
//        Batch 11 (Q281–Q300) – Advanced Java 8 Interview Programs
//       // ________________________________________
//        Q281. Find Top 5 Highest Numbers
//        List<Integer> list = Arrays.asList(12,45,67,89,23,90,34,100);
//
//        List<Integer> result =
//                list.stream()
//                        .sorted(Comparator.reverseOrder())
//                        .limit(5)
//                        .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q282. Find Bottom 5 Numbers
//        List<Integer> list = Arrays.asList(12,45,67,89,23,90,34,100);
//
//        List<Integer> result =
//                list.stream()
//                        .sorted()
//                        .limit(5)
//                        .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q283. Skip First 5 Numbers
//        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);
//
//        list.stream()
//                .skip(5)
//                .forEach(System.out::println);
//       // ________________________________________
//        Q284. Multiply All Numbers
//        List<Integer> list = Arrays.asList(1,2,3,4,5);
//
//        int product =
//                list.stream()
//                        .reduce(1, (a,b) -> a*b);
//
//        System.out.println(product);
//       // ________________________________________
//        Q285. Find Maximum String Length
//        List<String> list =
//                Arrays.asList("Java","SpringBoot","Kafka","Microservices");
//
//        int max =
//                list.stream()
//                        .mapToInt(String::length)
//                        .max()
//                        .orElse(0);
//
//        System.out.println(max);
//       // ________________________________________
//        Q286. Find Minimum String Length
//        List<String> list =
//                Arrays.asList("Java","SpringBoot","Kafka","Microservices");
//
//        int min =
//                list.stream()
//                        .mapToInt(String::length)
//                        .min()
//                        .orElse(0);
//
//        System.out.println(min);
//       // ________________________________________
//        Q287. Sort Strings by Length
//        List<String> list =
//                Arrays.asList("Java","SpringBoot","Kafka","API");
//
//        list.stream()
//                .sorted(Comparator.comparing(String::length))
//                .forEach(System.out::println);
//       // ________________________________________
//        Q288. Reverse Sort Strings by Length
//        List<String> list =
//                Arrays.asList("Java","SpringBoot","Kafka","API");
//
//        list.stream()
//                .sorted(Comparator.comparing(String::length).reversed())
//                .forEach(System.out::println);
//       // ________________________________________
//        Q289. Convert List to Set
//        List<Integer> list =
//                Arrays.asList(1,2,2,3,4,4,5);
//
//        Set<Integer> result =
//                list.stream()
//                        .collect(Collectors.toSet());
//
//        System.out.println(result);
//       // ________________________________________
//        Q290. Convert Set to List
//        Set<Integer> set =
//                new HashSet<>(Arrays.asList(1,2,3,4));
//
//        List<Integer> result =
//                set.stream()
//                        .collect(Collectors.toList());
//
//        System.out.println(result);
//       // ________________________________________
//        Q291. Sort Map by Key
//        Map<Integer,String> map = new HashMap<>();
//
//        map.put(3,"C");
//        map.put(1,"A");
//        map.put(2,"B");
//
//        map.entrySet()
//                .stream()
//                .sorted(Map.Entry.comparingByKey())
//                .forEach(System.out::println);
//       // ________________________________________
//        Q292. Sort Map by Value
//        Map<Integer,String> map = new HashMap<>();
//
//        map.put(3,"C");
//        map.put(1,"A");
//        map.put(2,"B");
//
//        map.entrySet()
//                .stream()
//                .sorted(Map.Entry.comparingByValue())
//                .forEach(System.out::println);
//       // ________________________________________
//        Q293. Find Key with Maximum Value
//        Map<String,Integer> map = new HashMap<>();
//
//        map.put("Java",90);
//        map.put("Spring",95);
//        map.put("Kafka",80);
//
//        String result =
//                map.entrySet()
//                        .stream()
//                        .max(Map.Entry.comparingByValue())
//                        .map(Map.Entry::getKey)
//                        .orElse("");
//
//        System.out.println(result);
//       // ________________________________________
//        Q294. Find Key with Minimum Value
//        Map<String,Integer> map = new HashMap<>();
//
//        map.put("Java",90);
//        map.put("Spring",95);
//        map.put("Kafka",80);
//
//        String result =
//                map.entrySet()
//                        .stream()
//                        .min(Map.Entry.comparingByValue())
//                        .map(Map.Entry::getKey)
//                        .orElse("");
//
//        System.out.println(result);
//       // ________________________________________
//        Q295. Count Words
//        String str =
//                "java spring java kafka spring java";
//
//        Map<String,Long> result =
//                Arrays.stream(str.split(" "))
//                        .collect(Collectors.groupingBy(
//                                Function.identity(),
//                                Collectors.counting()));
//
//        System.out.println(result);
//       // ________________________________________
//        Q296. Find Duplicate Words
//        String str =
//                "java spring java kafka spring java";
//
//        Map<String,Long> map =
//                Arrays.stream(str.split(" "))
//                        .collect(Collectors.groupingBy(
//                                Function.identity(),
//                                Collectors.counting()));
//
//        map.entrySet()
//                .stream()
//                .filter(e -> e.getValue() > 1)
//                .forEach(System.out::println);
//       // ________________________________________
//        Q297. Find Longest String
//        List<String> list =
//                Arrays.asList("Java","SpringBoot","Kafka","Microservices");
//
//        String result =
//                list.stream()
//                        .max(Comparator.comparing(String::length))
//                        .orElse("");
//
//        System.out.println(result);
//       // ________________________________________
//        Q298. Find Shortest String
//        List<String> list =
//                Arrays.asList("Java","SpringBoot","Kafka","API");
//
//        String result =
//                list.stream()
//                        .min(Comparator.comparing(String::length))
//                        .orElse("");
//
//        System.out.println(result);
//       // ________________________________________
//        Q299. Join Strings
//        List<String> list =
//                Arrays.asList("Java","Spring","Kafka");
//
//        String result =
//                list.stream()
//                        .collect(Collectors.joining(", "));
//
//        System.out.println(result);
//       // ________________________________________
//        Q300. Comprehensive Employee Summary
//        Map<String, DoubleSummaryStatistics> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.summarizingDouble(Employee::getSalary)
//                        ));
//
//        result.forEach((dept, stats) -> {
//            System.out.println("Department : " + dept);
//            System.out.println("Count      : " + stats.getCount());
//            System.out.println("Sum        : " + stats.getSum());
//            System.out.println("Average    : " + stats.getAverage());
//            System.out.println("Min        : " + stats.getMin());
//            System.out.println("Max        : " + stats.getMax());
//        });
//       // ________________________________________
//🎉 Congratulations!
//                Yes. There are many hidden/useful terminal operations and collectors in Java 8 that interviewers expect you to know beyond sum().
//               // ________________________________________
//        1. sum()
//        int sum = Arrays.stream(arr).sum();
//       // ________________________________________
//        2. average()
//        double avg = Arrays.stream(arr)
//                .average()
//                .orElse(0);
//       // ________________________________________
//        3. max()
//        int max = Arrays.stream(arr)
//                .max()
//                .orElse(0);
//       // ________________________________________
//        4. min()
//        int min = Arrays.stream(arr)
//                .min()
//                .orElse(0);
//       // ________________________________________
//        5. count()
//        long count = list.stream()
//                .filter(n -> n % 2 == 0)
//                .count();
//       // ________________________________________
//        6. reduce()
//        Sum
//        int sum = list.stream()
//                .reduce(0, Integer::sum);
//        Multiply
//        int product = list.stream()
//                .reduce(1, (a, b) -> a * b);
//        Maximum
//        int max = list.stream()
//                .reduce(Integer::max)
//                .orElse(0);
//       // ________________________________________
//        7. joining()
//        String result = list.stream()
//                .collect(Collectors.joining(","));
//        Output
//                Java,Spring,Kafka
//       // ________________________________________
//        8. counting()
//        long total = list.stream()
//                .collect(Collectors.counting());
//       // ________________________________________
//        9. averagingInt()
//        double avg = employees.stream()
//                .collect(Collectors.averagingInt(Employee::getAge));
//       // ________________________________________
//        10. averagingDouble()
//        double avg = employees.stream()
//                .collect(Collectors.averagingDouble(Employee::getSalary));
//       // ________________________________________
//        11. summingInt()
//        int total = employees.stream()
//                .collect(Collectors.summingInt(Employee::getAge));
//       // ________________________________________
//        12. summingDouble()
//        double total = employees.stream()
//                .collect(Collectors.summingDouble(Employee::getSalary));
//       // ________________________________________
//        13. summarizingInt()
//        Returns
//•	count
//•	sum
//•	min
//•	max
//•	average
//        IntSummaryStatistics stats =
//                employees.stream()
//                        .collect(Collectors.summarizingInt(Employee::getAge));
//
//        System.out.println(stats);
//       // ________________________________________
//        14. summarizingDouble()
//        DoubleSummaryStatistics stats =
//                employees.stream()
//                        .collect(Collectors.summarizingDouble(Employee::getSalary));
//       // ________________________________________
//        15. partitioningBy()
//        Map<Boolean,List<Integer>> map =
//                list.stream()
//                        .collect(Collectors.partitioningBy(
//                                n -> n % 2 == 0));
//        Output
//        true=[2,4,6]
//        false=[1,3,5]
//       // ________________________________________
//        16. groupingBy()
//        Map<String,List<Employee>> map =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment));
//       // ________________________________________
//        17. groupingBy + counting()
//        Map<String,Long> map =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.counting()));
//       // ________________________________________
//        18. groupingBy + maxBy()
//        Map<String,Optional<Employee>> map =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.maxBy(
//                                        Comparator.comparing(Employee::getSalary))));
//       // ________________________________________
//        19. mapping()
//        Map<String,List<String>> map =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.mapping(
//                                        Employee::getName,
//                                        Collectors.toList())));
//       // ________________________________________
//        20. collectingAndThen()
//        List<String> result =
//                list.stream()
//                        .collect(Collectors.collectingAndThen(
//                                Collectors.toList(),
//                                Collections::unmodifiableList));
//       // ________________________________________
//        21. toMap()
//        Map<Integer,String> map =
//                employees.stream()
//                        .collect(Collectors.toMap(
//                                Employee::getId,
//                                Employee::getName));
//       // ________________________________________
//        22. toSet()
//        Set<String> set =
//                list.stream()
//                        .collect(Collectors.toSet());
//       // ________________________________________
//        23. toCollection()
//        TreeSet<Integer> tree =
//                list.stream()
//                        .collect(Collectors.toCollection(TreeSet::new));
//       // ________________________________________
//        24. findFirst()
//        Integer n =
//                list.stream()
//                        .filter(i -> i > 10)
//                        .findFirst()
//                        .orElse(null);
//       // ________________________________________
//        25. findAny()
//        Integer n =
//                list.parallelStream()
//                        .findAny()
//                        .orElse(null);
//       // ________________________________________
//        26. anyMatch()
//        boolean found =
//                list.stream()
//                        .anyMatch(n -> n > 100);
//       // ________________________________________
//        27. allMatch()
//        boolean result =
//                list.stream()
//                        .allMatch(n -> n > 0);
//       // ________________________________________
//        28. noneMatch()
//        boolean result =
//                list.stream()
//                        .noneMatch(n -> n < 0);
//       // ________________________________________
//        29. distinct()
//        list.stream()
//                .distinct()
//                .forEach(System.out::println);
//       // ________________________________________
//        30. sorted()
//        list.stream()
//                .sorted()
//                .forEach(System.out::println);
//        Descending
//        list.stream()
//                .sorted(Comparator.reverseOrder())
//                .forEach(System.out::println);
//       // ________________________________________
//        31. skip()
//        list.stream()
//                .skip(5)
//                .forEach(System.out::println);
//       // ________________________________________
//        32. limit()
//        list.stream()
//                .limit(3)
//                .forEach(System.out::println);
//       // ________________________________________
//        33. peek()
//        Useful for debugging.
//                list.stream()
//                .peek(System.out::println)
//                .map(String::toUpperCase)
//                .collect(Collectors.toList());
//       // ________________________________________
//        34. flatMap()
//        List<String> skills =
//                employees.stream()
//                        .flatMap(e -> e.getSkills().stream())
//                        .collect(Collectors.toList());
//       // ________________________________________
//        35. boxed()
//        Arrays.stream(arr)
//                .boxed()
//                .collect(Collectors.toList());
//       // ________________________________________
//        36. mapToInt()
//        int sum =
//                list.stream()
//                        .mapToInt(Integer::intValue)
//                        .sum();
//       // ________________________________________
//        37. mapToDouble()
//        double sum =
//                employees.stream()
//                        .mapToDouble(Employee::getSalary)
//                        .sum();
//       // ________________________________________
//        38. mapToLong()
//        long total =
//                list.stream()
//                        .mapToLong(Long::valueOf)
//                        .sum();
//       // ________________________________________
//        39. IntSummaryStatistics ⭐⭐⭐⭐⭐
//        IntSummaryStatistics stats =
//                Arrays.stream(arr)
//                        .summaryStatistics();
//
//        System.out.println(stats.getCount());
//        System.out.println(stats.getSum());
//        System.out.println(stats.getAverage());
//        System.out.println(stats.getMax());
//        System.out.println(stats.getMin());
//       // ________________________________________
//        40. DoubleSummaryStatistics
//        DoubleSummaryStatistics stats =
//                employees.stream()
//                        .mapToDouble(Employee::getSalary)
//                        .summaryStatistics();
//       // ________________________________________
//⭐
//
//
//
//
//
//
//    }
//}
