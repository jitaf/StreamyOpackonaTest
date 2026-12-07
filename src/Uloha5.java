import java.util.*;

class Uloha5 {
    public static void main(String[] args) {
        List<Book> books = List.of(
                new Book("Java základy", 300),
                new Book("Stream API", 180),
                new Book("Algoritmy", 450),
                new Book("Testování", 220)
        );

        // 5a - Knihy nad 200 stran, od nejdelší po nejkratší
        System.out.println("Úloha 5a:");
        books.stream().filter(x -> x.pages > 200)
                .sorted((a, b) -> Integer.compare(b.pages, a.pages))
                .map(x -> x.title).forEach(System.out::println);

        // 5b - Průměrný počet stran všech knih
        double averagePages = books.stream().mapToInt(x -> x.pages).average().orElse(0);
        System.out.println("Úloha 5b: " + averagePages);
    }
}

// Třída knihy ve stejném souboru
class Book {
    String title;
    int pages;

    public Book(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }
}
