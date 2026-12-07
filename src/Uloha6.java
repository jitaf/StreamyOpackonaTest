import java.util.*;

class Uloha6 {
    public static void main(String[] args) {
        List<String> names = List.of("Eva", "Adam", "Tereza", "Radim", "Jan", "Marek");

        // Seřazení podle posledního písmene jména
        List<String> sortedNames = names.stream()
                .sorted(Comparator.comparing(x -> x.charAt(x.length() - 1)))
                .toList();
        System.out.println("Úloha 6: " + sortedNames);
    }
}
