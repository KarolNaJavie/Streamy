package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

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
        List<Integer> multiplied = withoutDuplicates.stream().map(n -> n * 2) // wez kazdy element i wykonaj na nim mnozenie x2
                .toList();
        System.out.println(multiplied);

        //OPERATOR Method reference ::

        for (Integer n : withoutDuplicates) {
            System.out.println(n + "petla for each");
        }

        withoutDuplicates.stream().forEach(System.out::println); //to skrotowy zapis wywylania tej meotdy

//        listaUserow.stream().forEach(User::introduce); //to np dla userow ktorzy maja metode introduce

        //PODSTAWOWE METODY NA STREAMACH
        //1. stream() pobiera steram z kolekcji
        withoutDuplicates.stream();

        //2. filter filtrowac elementy
        List<Integer> asd = withoutDuplicates.stream().filter(n -> n % 2 == 0).toList();

        // 3. map() – zamienia element na inny
        withDuplicates.stream().map(n -> n * 2).toList();

        //4. distinct() - usuwa duplikaty
        withDuplicates.stream().distinct().toList();

        //5. sorted() - sortuje rosnaco
        withDuplicates.stream().sorted().toList();

        //6. sorted(Comparator) - sortuje wg reguly tu malejaco
        withDuplicates.stream().sorted(Comparator.reverseOrder()).toList();

        //7. limit() - okresla pierwsze N elementow
        withDuplicates.stream().limit(2).toList();

        //8. skip() - pomija pierwsze n elementow
        withDuplicates.stream().skip(1).toList();

        //9. count() - liczy elementy (terminalna)
        long count = withoutDuplicates.stream().filter(n -> n % 2 == 0).count();
        System.out.println(count);

        //10. forEach() - wykonanie akcji na kazdym elemencie (terminalna)
        withDuplicates.stream().forEach(System.out::println);
        // analogicznie bylo by for each i System.out.println(n)
        //albo n -> Sytem.out.println(n)

        //11. findFirst() - bierze pierwszy element
        Optional<Integer> firstElement = withoutDuplicates.stream().findFirst(); //dont worry about Optional ;)

        //12. AnyMatch() = sprawdza czy chociaz 1 pasuje

        boolean anyEven = withoutDuplicates.stream().anyMatch(n -> n % 2 == 0);

        //13. AllMatch() - sprawdza czy wszystkie pasuja

        boolean allEven = withoutDuplicates.stream().allMatch(n -> n % 2 == 0);

        //14. peek() - podglad elementow do debugowania
        withDuplicates.stream().peek(n -> System.out.println(n)).toList();

        //15. flatMap() - splszcza struktury
        //JESZCZE PRZEROBIC NA LEKCJI

        List<List<String>> group = List.of(List.of("Adix", "Karol"), List.of("Luki", "Sonia"), List.of("Ciri"));
        System.out.println(group);

        List<String> afterFlatMap = group.stream().flatMap(list -> list.stream()).toList();
        System.out.println(afterFlatMap);


        List<Integer> liczby = List.of(1, 2, 2, 3, 4, 5, 6);
//        1) Wyswietl tylko liczby nieparzyste
        List<Integer> nieParzyste = liczby.stream().filter(n -> n % 2 == 1).toList();
//        2) Podnies wszystkie liczby do kwadratu
        List<Integer> podniesioneDoKwadratu = liczby.stream().map(n -> n * n).toList();

//        3) Wyswietl liczby wieksze niz 5
        List<Integer> wiekszeOd5 = liczby.stream().filter(n -> n > 5).toList();

//        4) Usun duplikaty z listy
        List<Integer> bezDuplikatow = liczby.stream().distinct().toList();
//        5) Posortuj liste malejaco
        List<Integer> malejace = liczby.stream().sorted(Comparator.reverseOrder()).toList();

//        6) Wez pierwsze 3 elementy
        List<Integer> pierwszeTrzy = liczby.stream().limit(3).toList();
//        System.out.println(pierwszeTrzy);
//
//        System.out.println("pierwsze trzy" + pierwszeTrzy);

//        7) Pomin pierwsze 2 elementy
        List<Integer> pominiete2 = liczby.stream().skip(2).toList();
//        8) Sprawdz czy lista zawiera liczbe parzysta
        Boolean czyParzysta = liczby.stream().anyMatch(n -> n % 2 == 0);

//        9) Sprawdz czy wszystkie liczby sa dodatnie
        Boolean czyWszystkieParzyste = liczby.stream().allMatch(n -> n > 0);

//        10) Policz ilosc elementow
        long iloscElementow = liczby.stream().count();
//        System.out.println(iloscElementow);

//        11) Zamien liczby na String
        String liczbyNaTekst = liczby.stream().toString();

//        12) Wyswietl wszystkie elementy forEach
        liczby.stream().forEach(System.out::println);

//        13) Uzyj peek do debugowania

//        14) Z listy list zrob jedna liste (flatMap) to mielismy jeszce na next lekcji omowic
        List<List<Integer>> listaList = new ArrayList<>();
        List<Integer> losoweLiczby = List.of(1, 1, 2, 3, 55, 6);
        listaList.add(liczby);
        listaList.add(losoweLiczby);
        System.out.println(listaList.stream().flatMap(list -> list.stream()));  // wtf przestalo dzialac

//        15) Porownaj rozwiazanie stream vs for

//        ODP: streamy sa bardziej czytelne, maja wbudowane metody ktore wymagaja wiecej pisania w wersji "for"
        System.out.println("------PRZYKLAD LAZINESS I DO CZEGO UZYWAMY PEEK---------");
        Stream.of(9, 0, 9, 9, 7, 8, 3, 4, 5, 6, 5, 4, 5, 4, 1, 2, 3, 2, 1, 1, 1, 0, 9, 5).peek(el -> System.out.println(el + "\tSTART")).filter(el -> el % 2 != 0) //tu filtujemy
                .peek(el -> System.out.println(el + "\tAFTER FILTER")) // a tu sprawdzamy czy sie udalo
                .distinct().peek(el -> System.out.println(el + "\tAFTER DISTINCT")).sorted().forEach(el -> System.out.println(el + "\tFINISH"));

        //FLAT MAP
        //map: 1 element ->(cos tam zmieniamy) 1 element
        //flat mapa: 1 element -> wiele elementow
        //splaszczenie/rozpakowanie struktury

        //NP:
        List<String> klasa1B = List.of("Adix", "Karol");
        List<String> klasa1E = List.of("Jasiu", "Marek");
        List<String> klasa1H = List.of("Tomek", "Ziomek");

        List<List<String>> listaWszystkichKlasZUczniami = List.of(klasa1B, klasa1E, klasa1H);
        System.out.println(listaWszystkichKlasZUczniami);

        List<String> wszyscyUczniowie = new ArrayList<>();

        for (List<String> klasa : listaWszystkichKlasZUczniami) {
            for (String uczen : klasa) {
                wszyscyUczniowie.add(uczen);
            }
        }

        List<String> wszyscyUczniowieFlatMap = listaWszystkichKlasZUczniami.stream().flatMap(klasa -> klasa.stream()).toList();
        System.out.println(wszyscyUczniowieFlatMap);

        //OPTIONALE
        System.out.println("OPTIONALS");
        //User user = findUserById(111) // jak by go nie bylo to mamy null
        //if(user != null) { cos tam zrob) jak nie zobimy to mamy NullPointerException
        //Optional<User> user = findUserById(111) // teraz jak go nie bedzie to nie ebdzie null tylko Optional ktory ma w sobie nulla

        //3 glowne metody
        Optional<String> test = Optional.empty(); // po prostu tworzy nam obiekt Optional bez nieczego w srodku
        System.out.println(test);

        Optional<String> test1 = Optional.of("test"); //tworzy Optional z wartoscia podana w srodku
        System.out.println(test1);

        Optional<String> test2 = Optional.ofNullable(null); //tego uzywamy w momencie gdy spodziewamy sie ze wartosc zwrocona moze byc nullem
        System.out.println(test2);

        //symulacja zwracania usera z bazy
        Optional<String> userFromDB = Optional.ofNullable(findUserByID(111));
        System.out.println(userFromDB);
        //tu mamy optional empty
        //analogicznie ifem

        String userFromDB1 = findUserByID(111);
        System.out.println(userFromDB1);
        //a tu mamy nulla


//        ================================================================================
//        DLACZEGO NIE UŻYWAMY ZAWSZE ofNullable()?
//        ================================================================================
//
//        Bo of() + empty() to ŚWIADOMA DECYZJA PROGRAMISTY:
//
//        - wiem, że wartość istnieje -> of()
//        - wiem, że jej nie ma -> empty()
//
//        ofNullable() NIE SŁUŻY do podejmowania tej decyzji.
//
//
//        ofNullable():
//        - bierze istniejącą zmienną
//        - null -> Optional.empty()
//        - nie-null -> Optional.of(value)
//
//        ofNullable NIE TWORZY decyzji.
//        ofNullable ją TŁUMACZY na Optionala.
//
        //NAJWAZNIEJSZE METODY


        //isPresent()
        Optional<String> name = Optional.of("Adix");
        //sprawdza czy optional nie jest empty
        if (name.isPresent()) {
            System.out.println(name.get());
        }

        //ifPresent()
        name.ifPresent(n -> System.out.println(n));

        //get()

        name.get(); //wyciaga nam wartosc z optionala ALE jak bedzie empty to rzuci wyjatek! uzywamy rzadko

        //orElse() i orElseGet()

        //orElse wykona sie zawsze
        //orElseGet wykona sie tylko gdy optional jest pusty

        Optional<String> opt = Optional.of("TEST");
        Optional<String> optEmpty = Optional.empty();
        String r1 = opt.orElse(someExpensiveMethod()); //wykona sie zawsze, nawet jezeli optional nie jest empty, to zwroci tego optionala ale metode wykona i tak
//        String r2 = optEmpty.orElseGet(() -> someExpensiveMethod()); // wykona metode tylko wtedy kiedy optional bedzie pusty

        System.out.println(r1);
//        System.out.println(r2);

        System.out.println("\nzadania\n");
        System.out.println("\nzadanie 1\n");
//       1 Greet
//        Masz dwa przypadki: w jednym Optional zawiera nick, w drugim jest pusty. Napisz metodę greet(Optional<String> nick), która ma wypisać przywitanie.
//        Jeśli nick jest dostępny, ma się pojawić w tekście. Jeśli go nie ma, metoda ma przywitać „Gościa”.
//        Dane testowe do uruchomienia w main:
//
//    •    Optional.of("Adi")
//    •    Optional.empty()
        greet(Optional.of("Adi"));
        greet(Optional.empty());

        System.out.println("\nzadanie 2\n");
//       2 displayName
//        Napisz metodę displayName(String firstName, String lastName), która wybiera nazwę do wyświetlenia.
//        Najpierw próbuje użyć imienia. Jeśli z imienia „nic sensownego nie wychodzi”, wtedy próbuje użyć nazwiska.
//        Jeśli z żadnego pola nie da się sensownie zbudować nazwy, zwraca "Unknown".
//                Dane testowe do uruchomienia w main:
//
//    •    ("  Adrian  ", "Kowalski") → wynik ma być Adrian
//    •    ("   ", "  Kowalski ") → wynik ma być Kowalski
//    •    (null, "   ") → wynik ma być Unknown
        displayName("   Adrian  ", "Kowalski");
        displayName("   ", "Kowalski");
        displayName(null, "   ");

        System.out.println("\nZadanie 3\n");
//       3  safeCity (User → Address → city)
//        Stwórz klasy User i Address. Użytkownik może mieć adres, ale nie musi. Adres może mieć nazwę miasta, ale też może jej nie mieć.
//        Napisz metodę safeCity(User user), która zwraca nazwę miasta, jeśli da się ją sensownie odczytać, a jeśli się nie da — zwraca "NO_CITY".
//                Dane testowe do uruchomienia w main:
//
//    •    new User(new Address("  Kraków ")) → Kraków
//    •    new User(new Address("   ")) → NO_CITY
//    •    new User(null) → NO_CITY
//    •    null → NO_CITY
        System.out.println(safeCity(new User(new Adress("   Krakow   "))));
        System.out.println(safeCity(new User(new Adress("    "))));
        System.out.println(safeCity(new User(null)));
        System.out.println(safeCity(null));

        System.out.println("\nzadnaie 4\n");
//      4  orElse vs orElseGet – obserwacja
//        Napisz metodę fetchFromExternal(), która udaje wywołanie zewnętrznego źródła danych: ma wypisać calling API... i zwrócić "API_VALUE".
//                W main przygotuj dwa Optional-e: jeden z wartością "CACHE", drugi pusty. Następnie uruchom cztery przypadki (dla obu Optionali po dwie wersje pobierania wartości) i wypisz wyniki.
//                Na końcu dopisz krótki komentarz: w których przypadkach naprawdę pojawia się napis calling API... i z czego to wynika.
            Optional<String> a = Optional.of("CACHE");
            Optional<String> b = Optional.empty();
        System.out.println("orElse: ");
        System.out.println(a.orElse(fetchFromExternal()));
        System.out.println(b.orElse(fetchFromExternal()));
        System.out.println("Wniosek: methoda orElse zawsze 'laczy sie' z API nawet jesli nie pobiera API value i zwraca CACHE \n-methoda orElse wywowuje methode zawsze nawet gdy nie lapie zwracanej wartosci");
        System.out.println("\norElseGet");
        System.out.println(a.orElseGet(Main::fetchFromExternal));
        System.out.println(b.orElseGet(Main::fetchFromExternal));
        System.out.println("Wniosek: orElseGet wynokuje 'polaczenie' z API tylko kiedy nie ma wartosci CACHE i pobiera API value \nw przeciwnym razie nic sie nie wykonuje z methody fetchFromExternal");
    }

    //metoda symulujaca zwracanie usera z bazy
    public static String findUserByID(int id) {
        return null;
    }

    public static String someExpensiveMethod() {
        //tutaj jakies pokurwione oblcizenia trwajace 10 min
        System.out.println("TO DZIALA MIMIO WSZYSTKO");
        return "ASD";
    }

    public static void greet(Optional<String> name) {
        System.out.println("Witaj " + name.orElse("gosciu"));
    }

    public static void displayName(String firstName, String lastName) {
        Optional<String> name = Optional.ofNullable(firstName).filter(s -> !s.isBlank()).map(String::trim);
        Optional<String> surname = Optional.ofNullable(lastName).filter(s -> !s.isBlank()).map(String::trim);
        if (name.isPresent()) {
            System.out.println(name.get());
        } else {
            System.out.println(surname.orElseGet(() -> "unknown"));
        }

    }

    public static String safeCity(User user) {
        String miasto = Optional.ofNullable(user)
                .map(User::getAdress)
                .map(Adress::getMiasto)
                .filter(s -> !s.isBlank())
                .map(String::trim)
                .orElseGet(() -> "NO_CITY");
        return miasto;
    }
    public static String fetchFromExternal(){
        System.out.println("Calling API...");
        return "API value";
    }
}
