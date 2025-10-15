package org.example.Homework4;

import java.util.Arrays;

public class ArrayAnalyzer {
    private final int[] array;

    public ArrayAnalyzer(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Массив не должен быть пустым");
        }
        this.array = array;
    }

    public int findMax() {
        int max = array[0];
        for (int value : array) {
            if (value > max) max = value;
        }
        return max;
    }

    public int findMin() {
        int min = array[0];
        for (int value : array) {
            if (value < min) min = value;
        }
        return min;
    }

    public double calculateAverage() {
        long sum = 0;
        for (int value : array) {
            sum += value;
        }
        return (double) sum / array.length;
    }

    public int[] sortAscending() {
        int[] copy = array.clone();
        Arrays.sort(copy);
        return copy;
    }

    public int[] sortDescending() {
        int[] copy = sortAscending();

        for (int i = 0; i < copy.length / 2; i++) {
            int temp = copy[i];
            copy[i] = copy[copy.length - 1 - i];
            copy[copy.length - 1 - i] = temp;
        }
        return copy;
    }

    public int[] getOriginalArray() {
        return array.clone();
    }
}



