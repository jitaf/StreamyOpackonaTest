import java.util.*;
import java.util.stream.*;

class Uloha3 {
    public static void main(String[] args) {
        List<String> entries = List.of("Anna:1234", "Petr:6789", "Karel:1357", "Anna:4321");

        // 3a - Získání jmen a odstranění duplicit
        List<String> uniqueNames = entries.stream()
                .map(x -> x.split(":")[0]).distinct().toList();
        System.out.println("Úloha 3a: " + uniqueNames);

        // 3b - Seskupení čísel podle jména
        Map<String, List<String>> phones = entries.stream()
                .collect(Collectors.groupingBy(
                        x -> x.split(":")[0], // Jméno je klíč
                        Collectors.mapping(x -> x.split(":")[1], Collectors.toList())
                ));
        System.out.println("Úloha 3b: " + phones);

        // 3c - Počet různých jmen
        long count = entries.stream().map(x -> x.split(":")[0]).distinct().count();
        System.out.println("Úloha 3c: " + count);
    }
}
