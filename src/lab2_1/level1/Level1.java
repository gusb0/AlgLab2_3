package level1;

import java.util.Scanner;

public class Level1 {

    public static void solve() {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть кількість питань: ");
        int n = scanner.nextInt();

        System.out.print("Введіть кількість питань у білеті: ");
        int k = scanner.nextInt();

        long result = combination(n, k);

        System.out.println("Тип вибірки: Комбінації без повторень");
        System.out.println("Кількість можливих білетів: " + result);
    }

    private static long combination(int n, int k) {
        return factorial(n) / (factorial(k) * factorial(n - k));
    }

    private static long factorial(int n) {

        long result = 1;

        for (int i = 2; i <= n; i++) {
            result *= i;
        }

        return result;
    }
}