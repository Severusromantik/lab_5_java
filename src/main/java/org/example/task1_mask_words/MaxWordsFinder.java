package org.example.task1_mask_words;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class MaxWordsFinder {

    /**
     * Знаходить рядок із максимальною кількістю слів у вказаному файлі.
     */
    public String findLineWithMaxWords(String filePath) {
        String lineWithMaxWords = null;
        int maxWordCount = -1;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String currentLine;

            // Читаємо файл рядок за рядком
            while ((currentLine = reader.readLine()) != null) {
                String[] words = currentLine.trim().split("\\s+");

                int currentWordCount = (currentLine.trim().isEmpty()) ? 0 : words.length;

                // Перевіряємо, чи поточний рядок має більше слів
                if (currentWordCount > maxWordCount) {
                    maxWordCount = currentWordCount;
                    lineWithMaxWords = currentLine;
                }
            }

        } catch (IOException e) {
            System.err.println("Помилка при роботі з файлом " + filePath + ": " + e.getMessage());
        }

        return lineWithMaxWords;
    }
}