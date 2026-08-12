package Strings;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class count_a_in_each_word {
    public static void main(String[] args) {
        List<String> strings = Arrays.asList("apple","banana","mango","ant","angur","nothing");

        Map<String,Long> countA= strings.stream().collect(Collectors.toMap(
                s->s,s->s.toLowerCase().chars().filter(ch->ch=='a').count()));



        Map<String,Long> map = strings.stream()
                .collect(Collectors.toMap(s->s,s -> s.toLowerCase().chars().filter(c->c=='a').count()));

        System.out.println("Count of A "+countA);
    }
}
