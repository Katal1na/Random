import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[] numbers = new int[20];
        Random random = new Random();


        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(201) - 100;
        }


        System.out.print("Елементи масиву: [");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) System.out.print(", ");
        }
        System.out.println("]");


        int negativeSum = 0;
        for (int num : numbers) {
            if (num < 0) negativeSum += num;
        }
        System.out.println("\nСума від'ємних чисел: " + negativeSum);


        int evenCount = 0, oddCount = 0;
        for (int num : numbers) {
            if (num % 2 == 0)
                evenCount++;
            else
                oddCount++;
        }
        System.out.println("Кількість парних чисел: " + evenCount);
        System.out.println("Кількість непарних чисел: " + oddCount);


        int min = numbers[0], max = numbers[0];
        int minIndex = 0, maxIndex = 0;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
                minIndex = i;
            }
            if (numbers[i] > max) {
                max = numbers[i];
                maxIndex = i;
            }
        }

        System.out.println("\nНайменший елемент: " + min + " (з індексом " + minIndex + ")");
        System.out.println("Найбільший елемент: " + max + " (з індексом " + maxIndex + ")");


        int firstNegativeIndex = -1;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < 0) {
                firstNegativeIndex = i;
                break;
            }
        }

        if (firstNegativeIndex == -1 || firstNegativeIndex == numbers.length - 1) {
            System.out.println("\nВід'ємних чисел немає або після першого від'ємного немає елементів.");
        } else {
            double sumAfterNegative = 0;
            int countAfterNegative = 0;

            for (int i = firstNegativeIndex + 1; i < numbers.length; i++) {
                sumAfterNegative += numbers[i];
                countAfterNegative++;
            }

            double average = sumAfterNegative / countAfterNegative;
            System.out.printf("\nСереднє арифметичне чисел після першого від'ємного числа: %.2f\n", average);
        }
    }
}
