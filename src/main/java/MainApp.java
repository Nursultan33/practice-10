import java.util.*;

public class MainApp {

    public static void main(String[] args) {
        List<String> list6 = new ArrayList<>(Arrays.asList("A", "AAA", "AA", "AAAA", "A"));
        Iterator var2 = list6.iterator();

        while (var2.hasNext()) {
            String s = (String)var2.next();
            System.out.println(s);
            if (s.length() > 2) {
                var2.remove();
            }
        }



        List<String> list5 = new LinkedList<>(); // Лучше работать с интерфейсами или родительскими классами чем непосредственно с классом объекта
        List<String> list4 = new ArrayList<>();



        ArrayList<String> list3 = new ArrayList<>(100_000); // LinkedList имеет все те же методы, что и ArrayList
        System.out.println(list3);
        System.out.println(list3.size());
        list3.add("1");
        System.out.println(list3);
        System.out.println(list3.size());


        list3.add("2");
        System.out.println(list3);
        System.out.println(list3.size());


        list3.add(3, "3");
        System.out.println(list3);
        System.out.println(list3.size());


        System.out.println(list3.get(0));


        list3.set(0, "3");
        System.out.println(list3);
        System.out.println(list3.size());


        System.out.println(list3.remove(0));
        System.out.println(list3);
        System.out.println(list3.size());


        System.out.println(list3.remove("3"));
        System.out.println(list3);
        System.out.println(list3.size());


        System.out.println(list3.contains("2"));


        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(2);
        list2.add(Integer.valueOf(3));
        System.out.println(list2);



        ArrayList<String> list = new ArrayList<>();
        list.add("Hello");
        for (int i = 0; i < 3; i++) {
            list.add("A");
        }
        for (int i = 0; i < 5; i++) {
            list.add("B");
        }
        for (int i = 0; i < 8; i++) {
            list.add("C");
        }
        System.out.println(list);
    }

}
