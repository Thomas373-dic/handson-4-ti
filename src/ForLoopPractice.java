/**
 * Hands-On Practice: For Loop
 *
 * LEARNING OBJECTIVES:
 * 1. Understand for loop syntax and components
 * 2. Practice initialization, condition, and increment
 * 3. Learn different for loop patterns
 *
 * INSTRUCTIONS:
 * 1. Complete all TODO exercises below
 * 2. Run the program to test your solutions
 * 3. Experiment with different increment patterns
 */

public class ForLoopPractice {
    public static void main(String[] args) {
        System.out.println("=== LATIHAN FOR LOOP ===\n");

        // TODO 1: Cetak 1 sampai 10
        System.out.println("TODO 1: Cetak 1 sampai 10");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // TODO 2: Bilangan Genap
        System.out.println("TODO 2: Bilangan genap 2 sampai 20");
        for (int i = 2; i <= 20; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // TODO 3: Hitung Mundur
        System.out.println("TODO 3: Hitung mundur 10 sampai 1");
        for (int i = 10; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // TODO 4: Kelipatan 5
        System.out.println("TODO 4: Kelipatan 5 (5 sampai 50)");
        for (int i = 5; i <= 50; i += 5) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // TODO 5: Cetak elemen array
        System.out.println("TODO 5: Cetak elemen array");
        int[] numbers = {10, 20, 30, 40, 50};
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println("\n");

        // TODO 6: Jumlah 1 sampai 100
        System.out.println("TODO 6: Jumlah 1 sampai 100");
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println("Jumlah: " + sum + "\n");

        // TODO 7: Faktorial 6
        System.out.println("TODO 7: Faktorial dari 6");
        int factorial = 1;
        for (int i = 1; i <= 6; i++) {
            factorial *= i;
        }
        System.out.println("6! = " + factorial + "\n");

        // TODO 8: Cetak tiap karakter
        System.out.println("TODO 8: Cetak tiap karakter dari 'HELLO'");
        String word = "HELLO";
        for (int i = 0; i < word.length(); i++) {
            System.out.println(word.charAt(i));
        }
        System.out.println();

        // TODO 9: Tabel perkalian 7
        System.out.println("TODO 9: Tabel perkalian 7");
        for (int i = 1; i <= 10; i++) {
            System.out.println("7 x " + i + " = " + (7 * i));
        }
        System.out.println();

        // TODO 10: Nested loop - grid 4x4
        System.out.println("TODO 10: Grid 4x4 bintang");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();

        // TODO 11: Jumlah elemen array
        System.out.println("TODO 11: Jumlah elemen array");
        int[] values = {15, 25, 35, 45, 55};
        int arraySum = 0;
        for (int i = 0; i < values.length; i++) {
            arraySum += values[i];
        }
        System.out.println("Jumlah array: " + arraySum + "\n");

        // TODO 12: Cari nilai maksimum
        System.out.println("TODO 12: Cari nilai maksimum di array");
        int[] data = {23, 67, 45, 89, 12, 78, 34};
        int max = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i] > max) {
                max = data[i];
            }
        }
        System.out.println("Nilai maksimum: " + max + "\n");

        // TODO 13: Cetak array terbalik
        System.out.println("TODO 13: Cetak array terbalik");
        String[] fruits = {"Apple", "Banana", "Cherry", "Date", "Elderberry"};
        for (int i = fruits.length - 1; i >= 0; i--) {
            System.out.print(fruits[i] + " ");
        }
        System.out.println("\n");

        // TODO 14: Pola segitiga bintang
        System.out.println("TODO 14: Pola segitiga bintang");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
