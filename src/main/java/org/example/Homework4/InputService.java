package org.example.Homework4;
import java.util.Scanner;
import static org.example.Validator.validator;

public class InputService {
    private final Scanner scanner;

    public InputService(Scanner scanner) {
        this.scanner = scanner;
    }

    public int readMinPoint() {
        System.out.println("Введите минимальную границу генерации чисел в массиве: ");
        int min = validator(scanner);

        if (min < 0) {
            throw new IllegalArgumentException("Минимальное значение не должно быть отрицательным");
        }
        return min;
    }

    public int readMaxPoint(int minPoint) {
        System.out.println("Введите максимальную границу генерации чисел в массиве:");
        int max = validator(scanner);
        if (max < minPoint) {
            throw new IllegalArgumentException("Максимальная граница должна быть >= минимальной");
        }
        return max;
    }

    public int readArrayLength() {
        System.out.println("Введите длину массива: ");
        int length = validator(scanner);
        if (length <= 0) {
            throw new IllegalArgumentException("Длина массива должна быть больше 0");
        }
        return length;
    }
}

