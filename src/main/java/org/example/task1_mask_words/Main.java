package org.example.task1_mask_words;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MaxWordsFinder finder = new MaxWordsFinder();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введіть повний шлях до файлу:");
        String filePath = scanner.nextLine();

        System.out.println("--- Початок пошуку ---");

        String resultLine = finder.findLineWithMaxWords(filePath);

        System.out.println("--- Результат ---");
        if (resultLine != null) {
            int maxWords = resultLine.trim().split("\\s+").length;

            System.out.println("Рядок із максимальною кількістю слів: " + resultLine);
            System.out.println("Кількість слів: " + maxWords);
        } else {
            System.out.println("Не вдалося знайти рядок (файл порожній або сталася помилка).");
        }

        scanner.close();
    }
}