package Three_Hundred_programs;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class PracticeTest {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1,2,3,2,4,5,1);
        System.out.println("Orignal List"+list);
        //find duplicates
        Set<Integer> set = new HashSet<>();
        List<Integer> l = list.stream().filter(n->!set.add(n)).collect(Collectors.toList());
        System.out.println("find Duplicates"+l);

        //Remove Duplicate

        List<Integer> l1=list.stream().distinct().collect(Collectors.toList());
        System.out.println("Remove Duuplciates"+l1);

        //Second highest
        Integer highesNmber = list.stream()
                        .distinct()
                        .sorted(Comparator.reverseOrder())
                                .skip(1).findFirst().orElse(null);

        System.out.println("Second highest Number " + highesNmber);

        //sort List in Asecding Order
        List<Integer> sortList = list.stream().sorted().collect(Collectors.toList());
        System.out.println("Sort In Asceding Order " + sortList );

        //sort in Desceinding Order
        List<Integer> sortDesc = list.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println("Sor using Descinding Order "+sortDesc);

        //Sum Of Numbers
            int sum = list.stream().reduce(0,Integer::sum);
            long count = list.stream().count();
        System.out.println("Count of Numebrs "+count);
        System.out.println("Sum of Number " +sum);
    }
}
