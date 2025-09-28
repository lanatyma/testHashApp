package max;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.Arrays.asList;

public class Java8 {

    static int[] array = {1, 2, 3, 4, 5};
    String s = "name";
    static int i = 0;
    static int j = array.length;


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Java8 java8 = (Java8) o;
        return Objects.equals(s, java8.s);
    }

    @Override
    public int hashCode() {

        return Objects.hash(s);
    }

    public static void main(String[] args) {
        Washable sort = i -> System.out.println("h");
        sort.test(i);
        Java8 java8 = new Java8();

        List<String> list = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        map.entrySet().stream().forEach(entry -> System.out.println(entry.getKey()));

        list.add("one");
        list.add("two");
        list.stream().filter(x -> {
            System.out.println(x);
            return x.equals("one");
        }).count();
        Set set = list.stream().filter(x -> x.equals("one")).collect(Collectors.toSet());
        Stream.of(asList("one", "two"), asList("three", "four")).flatMap(Collection::stream).map(String::toUpperCase);
        int value = Stream.of(1, 2).min(Comparator.comparing(x -> x)).get();

        int count = Stream.of(1,2,3).reduce( 0, (acc, element) -> acc + element);


    }
}
