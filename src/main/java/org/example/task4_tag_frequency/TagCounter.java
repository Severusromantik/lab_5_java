package org.example.task4_tag_frequency;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class TagCounter {

    /**
     * Завантажує HTML з URL, підраховує частоту тегів і виводить результати.
     */
    public void processUrl(String url) {
        Map<String, Integer> tagFrequency = new HashMap<>();

        try {
            Document doc = Jsoup.connect(url)
                    .timeout(10000)
                    .get();

            Elements allElements = doc.getAllElements();

            for (Element element : allElements) {
                String tagName = element.tagName().toLowerCase();
                tagFrequency.put(tagName, tagFrequency.getOrDefault(tagName, 0) + 1);
            }

            System.out.println("\n=======================================================");
            System.out.println("Результати для URL: " + url);
            System.out.println("=======================================================");

            displaySortedByTagName(tagFrequency);

            displaySortedByFrequency(tagFrequency);

        } catch (IOException e) {
            System.err.println("Помилка I/O при завантаженні або парсингу URL: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Помилка: Некоректний формат URL. " + e.getMessage());
        }
    }

    /**
     * Виводить результати в порядку зростання тегів.
     */
    private void displaySortedByTagName(Map<String, Integer> frequencyMap) {
        System.out.println("\n--- a) Сортування за назвою тега (лексикографічний порядок) ---");

        frequencyMap.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry ->
                        System.out.printf("Тег: <%s> - Частота: %d\n", entry.getKey(), entry.getValue())
                );
    }

    /**
     * Виводить результати в порядку зростання частоти появи тегів.
     */
    private void displaySortedByFrequency(Map<String, Integer> frequencyMap) {
        System.out.println("\n--- b) Сортування за частотою появи (зростання) ---");

        frequencyMap.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue()
                        .thenComparing(Map.Entry.comparingByKey()))
                .forEach(entry ->
                        System.out.printf("Тег: <%s> - Частота: %d\n", entry.getKey(), entry.getValue())
                );
    }
}