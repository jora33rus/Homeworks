package org.example.Homework4;

public class ArrayGenerator {

    public int[] generateArray(int max, int length) {
        int[] array = new int[length];
            for (int i = 0; i < array.length; i++) {
                array[i] = (int) (Math.random() * max);

        }
        return array;
    }
}





