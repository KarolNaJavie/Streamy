package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Main {
    static void main() {
        List<Integer> withDuplicates = List.of(1, 2, 3, 3);
        System.out.println(withDuplicates);

        List<Integer> withoutDuplicates = withDuplicates.stream() //tu zamieniamy na stream nasza kolekcje
                .distinct() // pozbywa sie duplikatow
                .toList(); //tu mowimy ze chcemy zamieniec stream na liste

        System.out.println(withoutDuplicates);

        //OPERATOR LAMBDA ->
        // poj. element -> co z nim robimy

        //bez lambdy
        for (Integer n : withoutDuplicates) {
            int x = n * 2;
        }

        //z lambda
        List<Integer> multiplied = withoutDuplicates.stream()
                .map(n -> n * 2) // wez kazdy element i wykonaj na nim mnozenie x2
                .toList();
        System.out.println(multiplied);

        //OPERATOR Method reference ::

        for (Integer n : withoutDuplicates) {
            System.out.println(n + "petla for each");
        }

        withoutDuplicates.stream()
                .forEach(System.out::println); //to skrotowy zapis wywylania tej meotdy

//        listaUserow.stream().forEach(User::introduce); //to np dla userow ktorzy maja metode introduce

        //PODSTAWOWE METODY NA STREAMACH
        //1. stream() pobiera steram z kolekcji
        withoutDuplicates.stream();

        //2. filter filtrowac elementy
        List<Integer> asd = withoutDuplicates.stream()
                .filter(n -> n % 2 == 0)
                .toList();

        // 3. map() – zamienia element na inny
        withDuplicates.stream()
                .map(n -> n * 2)
                .toList();

        //4. distinct() - usuwa duplikaty
        withDuplicates.stream()
                .distinct()
                .toList();

        //5. sorted() - sortuje rosnaco
        withDuplicates.stream()
                .sorted()
                .toList();

        //6. sorted(Comparator) - sortuje wg reguly tu malejaco
        withDuplicates.stream()
                .sorted(Comparator.reverseOrder())
                .toList();

        //7. limit() - okresla pierwsze N elementow
        withDuplicates.stream()
                .limit(2)
                .toList();

        //8. skip() - pomija pierwsze n elementow
        withDuplicates.stream()
                .skip(1)
                .toList();

        //9. count() - liczy elementy (terminalna)
        long count = withoutDuplicates.stream()
                .filter(n -> n % 2 == 0)
                .count();
        System.out.println(count);

        //10. forEach() - wykonanie akcji na kazdym elemencie (terminalna)
        withDuplicates.stream().forEach(System.out::println);
        // analogicznie bylo by for each i System.out.println(n)
        //albo n -> Sytem.out.println(n)

        //11. findFirst() - bierze pierwszy element
        Optional<Integer> firstElement = withoutDuplicates.stream().findFirst(); //dont worry about Optional ;)

        //12. AnyMatch() = sprawdza czy chociaz 1 pasuje

        boolean anyEven = withoutDuplicates.stream()
                .anyMatch(n -> n % 2 == 0);

        //13. AllMatch() - sprawdza czy wszystkie pasuja

        boolean allEven = withoutDuplicates.stream()
                .allMatch(n -> n % 2 == 0);

        //14. peek() - podglad elementow do debugowania
        withDuplicates.stream()
                .peek(n -> System.out.println(n))
                .toList();

        //15. flatMap() - splszcza struktury
        //JESZCZE PRZEROBIC NA LEKCJI

        List<List<String>> group = List.of(
                List.of("Adix", "Karol"),
                List.of("Luki", "Sonia"),
                List.of("Ciri")
        );
        System.out.println(group);

        List<String> afterFlatMap = group.stream()
                .flatMap(list -> list.stream())
                .toList();
        System.out.println(afterFlatMap);


        List<Integer> liczby = List.of(1, 2, 2, 3, 4, 5, 6);
//        1) Wyswietl tylko liczby nieparzyste
        List<Integer> parzyste = liczby.stream()
                .filter(n -> n % 2 == 1)
                .toList();
//        2) Podnies wszystkie liczby do kwadratu
        List<Integer> podniesioneDoKwadratu = liczby.stream()
                .map(n -> n * n)
                .toList();

//        3) Wyswietl liczby wieksze niz 5
        List<Integer> wiekszeOd5 = liczby.stream()
                .filter(n -> n > 5)
                .toList();

//        4) Usun duplikaty z listy
        List<Integer> bezDuplikatow = liczby.stream()
                .distinct()
                .toList();
//        5) Posortuj liste malejaco
        List<Integer> malejace = liczby.stream()
                .sorted(Comparator.reverseOrder())
                .toList();

//        6) Wez pierwsze 3 elementy

//        7) Pomin pierwsze 2 elementy
        List<Integer> pominiete2 = liczby.stream()
                .skip(2)
                .toList();
//        8) Sprawdz czy lista zawiera liczbe parzysta
        Boolean czyParzysta = liczby.stream()
                .anyMatch(n -> n % 2 == 0);

//        9) Sprawdz czy wszystkie liczby sa dodatnie
        Boolean czyWszystkieParzyste = liczby.stream()
                .allMatch(n -> n > 0);

//        10) Policz ilosc elementow
        long iloscElementow = liczby.stream()
                .count();
//        System.out.println(iloscElementow);

//        11) Zamien liczby na String
        String liczbyNaTekst = liczby.stream()
                .toString();

//        12) Wyswietl wszystkie elementy forEach
        liczby.stream().forEach(System.out::println);

//        13) Uzyj peek do debugowania

//        14) Z listy list zrob jedna liste (flatMap) to mielismy jeszce na next lekcji omowic
        List<List<Integer>> listaList = new ArrayList<>();
        List<Integer> losoweLiczby = List.of(1, 1, 2, 3, 55, 6);
        listaList.add(liczby);
        listaList.add(losoweLiczby);
        System.out.println(listaList.stream().flatMap(List::stream));

//        15) Porownaj rozwiazanie stream vs for

//        ODP: streamy sa bardziej czytelne, maja wbudowane metody ktore wymagaja wiecej pisania w wersji "for"

    }
}
