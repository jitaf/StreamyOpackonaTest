import java.util.*;

class Uloha4 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(7, 2, 9, 4, 10, 3);

        // 4a - První sudé číslo větší než 5
        Optional<Integer> number = numbers.stream()
                .filter(x -> x % 2 == 0 && x > 5).findFirst();
        System.out.println("Úloha 4a: " + number);

        // 4b - Dvojnásobek, pokud číslo existuje
        System.out.println("Úloha 4b:");
        number.ifPresentOrElse(
                x -> System.out.println(x * 2),
                () -> System.out.println("nenalezeno")
        );
    }
}
