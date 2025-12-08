package org.example.task4_tag_frequency;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TagCounter tagCounter = new TagCounter();
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Аналізатор Частоти HTML Тегів ---");
        System.out.print("Введіть URL для аналізу (наприклад, https://google.com): ");

        String url = scanner.nextLine().trim();

        if (!url.isEmpty()) {
            tagCounter.processUrl(url);
        } else {
            System.out.println("URL не може бути порожнім.");
        }

        scanner.close();
    }
}