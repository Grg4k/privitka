package task3;

import java.util.Random;

public class task3_1 {
    public static void main(String[] args) {
        Random random = new Random();
        int number = 100 + random.nextInt(900); // Генерируем число от 100 до 999

        int hundreds = number / 100;
        int tens = (number / 10) % 10;
        int units = number % 10;
        int sum = hundreds + tens + units;

        System.out.println("Сгенерированное число: " + number);
        System.out.println("Сумма его цифр: " + sum);
    }
}