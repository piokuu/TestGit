import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj imie");
        String name = scanner.nextLine();
        System.out.println("Dzien dobry " + name);
        System.out.println("Dzisiaj jest 17 wrzesnia");
        System.out.println("Podaj wiek");
        int age = scanner.nextInt();
        System.out.println(name + " ma " + age + " lat");
        System.out.println("Dodano klase test");
    }
}