import java.lang.reflect.Array;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


        class Person {

            private String name;

            private int age;

            private String department;

            public Person(String name, int age, String department) {

                this.name = name;

                this.age = age;

                this.department = department;

            }

            public String getName() {

                return name;

            }

            public void setName(String name) {

                this.name = name;

            }

            public int getAge() {

                return age;

            }

            public void setAge(int age) {

                this.age = age;

            }

            @Override

            public String toString() {

                return "Person{" +

                        "name='" + name + '\'' +

                        ", age=" + age +

                        ", department='" + department + '\'' +

                        '}';

            }

            public String getDepartment() {

                return department;

            }

            public void setDepartment(String department) {

                this.department = department;

            }

            // Getters and setters (optional)

        }


        public class TestingC {


            public static void main(String[] args) {


                List<Person> people = Arrays.asList(

                        new Person("John", 21, "HR"),

                        new Person("Jane", 20, "Finance"),

                        new Person("Tom", 45, "HR"),

                        new Person("Alice", 17, "Finance"),

                        new Person("Bob", 29, "HR"),

                        new Person("Charlie", 30, "Finance")

                );

                //Write a function that takes a list of persons and returns a map where

                // the keys are departments, and the values are lists of persons sorted by their age in descending order.

//
//                Map<String,List<Person>> map=
//                        people.stream()
//                                .collect(Collectors.groupingBy(Person::getDepartment,
//                ()-> new TreeMap<>(Comparator.reverseOrder()),Collectors.toList()));
//                System.out.println("department"+map);

                Map<String, List<Person>> result = people.stream()
                        .collect(Collectors.groupingBy(
                                Person::getDepartment,
                                Collectors.collectingAndThen(
                                        Collectors.toList(),
                                        list -> list.stream()
                                                .sorted(Comparator.comparing(Person::getAge).reversed())
                                                .collect(Collectors.toList())
                                )
                        ));
            }

        }

