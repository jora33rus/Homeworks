package org.example;

import org.example.Homework4.ArrayAnalyzer;
import org.example.Homework4.ArrayGenerator;
import org.example.Homework4.InputService;

import java.util.Arrays;
import java.util.Scanner;

public class Homework1 {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            // 1. Ввод данных
            InputService input = new InputService(scanner);
            int min = input.readMinPoint();
            int max = input.readMaxPoint(min);
            int length = input.readArrayLength();

            // 2. Генерация массива
            ArrayGenerator generator = new ArrayGenerator();
            int[] rawArray = generator.generateArray(max, length);

            // 3. Анализ
            ArrayAnalyzer analyzer = new ArrayAnalyzer(rawArray);

            // 4. Вывод результатов
            System.out.println("Полученный массив: " + Arrays.toString(analyzer.getOriginalArray()));
            System.out.println("Максимальное значение: " + analyzer.findMax());
            System.out.println("Минимальное значение: " + analyzer.findMin());
            System.out.println("Среднее значение: " + analyzer.calculateAverage());
            System.out.println("Сортировка по возрастанию: " + Arrays.toString(analyzer.sortAscending()));
            System.out.println("Сортировка по убыванию: " + Arrays.toString(analyzer.sortDescending()));

        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }
}
