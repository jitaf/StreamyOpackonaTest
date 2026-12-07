import java.util.*;

class Uloha1 {
    public static void main(String[] args) {
        List<Integer> results = List.of(45, 78, 92, 60, 30, 89, 100, 55);

        // 1a - Vyber výsledky větší než 90
        System.out.println("Úloha 1a:");
        results.stream().filter(x -> x > 90).forEach(System.out::println);

        // 1b - Výpočet průměru
        double average = results.stream().mapToInt(x -> x).average().orElse(0);
        System.out.println("Úloha 1b: " + average);

        // 1c - Převod bodů na slovní hodnocení
        List<String> grades = results.stream().map(x -> {
            if (x < 50) return "nedostatečně - " + x;
            if (x < 65) return "dostatečně - " + x;
            if (x < 80) return "dobře - " + x;
            if (x < 90) return "chvalitebně - " + x;
            return "výborně - " + x;
        }).toList();
        System.out.println("Úloha 1c: " + grades);
    }
}
