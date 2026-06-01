package level2;

import java.util.Scanner;

public class Level2 {

    public static void solve() {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть символи через пробіл: ");
        String line = scanner.nextLine();

        String[] symbols = line.split("\\s+");

        System.out.print("Введіть довжину числа: ");
        int k = scanner.nextInt();

        long result = (long) Math.pow(symbols.length, k);

        System.out.println("Тип вибірки: Розміщення з повтореннями");
        System.out.println("Кількість символів: " + symbols.length);
        System.out.println("Кількість чисел: " + result);
    }
}