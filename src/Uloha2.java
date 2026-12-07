import java.util.*;

class Uloha2 {
    public static void main(String[] args) {
        String text = "Stream API v jazyce Java je mocný nástroj.";
        // Rozdělení podle mezer (tečka zůstává)
        String[] words = text.split(" ");

        // 2a - Slova s alespoň 5 znaky
        System.out.println("Úloha 2a:");
        Arrays.stream(words).filter(x -> x.length() >= 5).forEach(System.out::println);

        // 2b - Seznam délek slov
        List<Integer> lengths = Arrays.stream(words).map(x -> x.length()).toList();
        System.out.println("Úloha 2b: " + lengths);

        // 2c - Výběr delších slov a převod na velká písmena
        List<String> upperWords = Arrays.stream(words)
                .filter(x -> x.length() >= 4)
                .map(x -> x.toUpperCase()).toList();
        System.out.println("Úloha 2c: " + upperWords);
    }
}
