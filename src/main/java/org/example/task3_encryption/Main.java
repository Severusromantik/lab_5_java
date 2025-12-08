package org.example.task3_encryption;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CipherStreamHandler handler = new CipherStreamHandler();

        System.out.println("--- Шифрування та Дешифрування ---");
        System.out.print("Введіть ціле число як ключовий символ (наприклад, 3): ");
        String keyCharInput = scanner.nextLine();

        if (keyCharInput.isEmpty()) {
            System.err.println("Ключ не може бути порожнім.");
            return;
        }

        char keyChar = keyCharInput.charAt(0);
        int key = (int) keyChar;
        System.out.println("Вибраний ключ (код): " + key);

        String inputFile = "input.txt";
        String encryptedFile = "encrypted.dat";
        String decryptedFile = "decrypted.txt";

        try {
            handler.createTestInput(inputFile, "Дамо виставі роль, піймати те ким справді є король!");
        } catch (IOException e) {
            System.err.println("Помилка створення вхідного файлу: " + e.getMessage());
            return;
        }

        System.out.println("\n--- 1. ШИФРУВАННЯ ---");
        try {
            handler.encryptFile(inputFile, encryptedFile, key);
            System.out.println("Успішно зашифровано з '" + inputFile + "' у '" + encryptedFile + "'.");
        } catch (IOException e) {
            System.err.println("Помилка шифрування: " + e.getMessage());
        }

        System.out.println("\n--- 2. ДЕШИФРУВАННЯ ---");
        try {
            handler.decryptFile(encryptedFile, decryptedFile, key);
            System.out.println("Успішно дешифровано з '" + encryptedFile + "' у '" + decryptedFile + "'.");
            System.out.println("Перевірте вміст файлу: " + decryptedFile);
        } catch (IOException e) {
            System.err.println("Помилка дешифрування: " + e.getMessage());
        }

        scanner.close();
    }
}
