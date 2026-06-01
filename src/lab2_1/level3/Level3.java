package level3;

import java.io.FileWriter;
import java.io.IOException;

public class Level3 {

    public static void solve() {

        try (FileWriter writer = new FileWriter("tickets.txt")) {

            int count = 0;

            for (int i = 1; i <= 15; i++) {

                for (int j = i + 1; j <= 15; j++) {

                    count++;

                    writer.write(
                            "Білет " + count +
                                    ": Питання " + i +
                                    ", Питання " + j +
                                    System.lineSeparator()
                    );
                }
            }

            System.out.println("Файл tickets.txt успішно створено.");
            System.out.println("Записано 105 білетів.");

        } catch (IOException e) {

            System.out.println("Помилка запису файлу: " + e.getMessage());
        }
    }
}