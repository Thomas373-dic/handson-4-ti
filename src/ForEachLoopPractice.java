/**
 * Hands-On Practice: For-Each Loop (Enhanced For Loop)
 *
 * LEARNING OBJECTIVES:
 * 1. Understand for-each loop syntax and usage
 * 2. Learn when to use for-each vs traditional for loop
 * 3. Practice iterating through arrays and collections
 *
 * INSTRUCTIONS:
 * 1. Complete all TODO exercises below
 * 2. Run the program to test your solutions
 * 3. Compare with equivalent traditional for loops
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class ForEachLoopPractice {
    public static void main(String[] args) {
        System.out.println("=== LATIHAN FOR-EACH LOOP ===\n");


        // TODO 1: Iterasi array integer
        System.out.println("TODO 1: Cetak angka array");
        int[] numbers = {10, 20, 30, 40, 50};
        for (int num : numbers) { // setiap num akan berisi elemen array
            System.out.print(num + " ");
        }
        System.out.println("\n");

        // TODO 2: Array String
        System.out.println("TODO 2: Cetak semua buah");
        String[] fruits = {"Apel", "Pisang", "Ceri", "Kurma", "Elderberry"};
        for (String fruit : fruits) {
            System.out.print(fruit + " ");
        }
        System.out.println("\n");

        // TODO 3: Hitung jumlah (sum)
        System.out.println("TODO 3: Hitung jumlah semua nilai");
        int[] values = {15, 25, 35, 45, 55};
        int sum = 0;
        for (int val : values) {
            sum += val;
        }
        System.out.println("Jumlah: " + sum + "\n");

        // TODO 4: Cari nilai maksimum
        System.out.println("TODO 4: Cari nilai maksimum");
        int[] data = {23, 67, 45, 89, 12, 78, 34};
        int max = data[0];
        for (int d : data) {
            if (d > max) {
                max = d;
            }
        }
        System.out.println("Maksimum: " + max + "\n");

        // TODO 5: Hitung string dengan panjang > 5
        System.out.println("TODO 5: Hitung string panjang (>5 huruf)");
        String[] words = {"Java", "Programming", "Loop", "Enhanced", "Iteration"};
        int longStringCount = 0;
        for (String word : words) {
            if (word.length() > 5) {
                longStringCount++;
            }
        }
        System.out.println("Jumlah string > 5 huruf: " + longStringCount + "\n");

        // TODO 6: Gandakan elemen array
        System.out.println("TODO 6: Cetak angka digandakan");
        int[] original = {1, 2, 3, 4, 5};
        for (int o : original) {
            System.out.print((o * 2) + " ");
        }
        System.out.println("\n");

        // TODO 7: Karakter dengan nilai ASCII
        System.out.println("TODO 7: Cetak karakter + ASCII");
        char[] letters = {'A', 'B', 'C', 'D', 'E'};
        for (char c : letters) {
            System.out.println(c + " = " + (int) c);
        }
        System.out.println();

        // TODO 8: Hitung nilai true
        System.out.println("TODO 8: Hitung jumlah true");
        boolean[] flags = {true, false, true, true, false, true};
        int trueCount = 0;
        for (boolean flag : flags) {
            if (flag) {
                trueCount++;
            }
        }
        System.out.println("Jumlah true: " + trueCount + "\n");

        // TODO 9: Iterasi ArrayList
        System.out.println("TODO 9: Cetak warna dari ArrayList");
        List<String> colors = Arrays.asList("Merah", "Hijau", "Biru", "Kuning", "Ungu");
        for (String color : colors) {
            System.out.print(color + " ");
        }
        System.out.println("\n");

        // TODO 10: Cetak kata uppercase
        System.out.println("TODO 10: Cetak kata dalam huruf besar");
        String[] sentences = {"halo", "dunia", "java", "pemrograman"};
        for (String s : sentences) {
            System.out.print(s.toUpperCase() + " ");
        }
        System.out.println("\n");

        // TODO 11: Cari "Java" dalam array
        System.out.println("TODO 11: Cari kata 'Java'");
        String[] languages = {"Python", "Java", "C++", "JavaScript", "Go"};
        boolean found = false;
        for (String lang : languages) {
            if (lang.equals("Java")) {
                found = true;
                break;
            }
        }
        System.out.println("Java ditemukan: " + found + "\n");

        // TODO 12: Hitung rata-rata nilai
        System.out.println("TODO 12: Hitung rata-rata skor");
        double[] scores = {85.5, 92.0, 78.5, 96.0, 87.5};
        double total = 0.0;
        for (double sc : scores) {
            total += sc;
        }
        double average = total / scores.length;
        System.out.println("Rata-rata skor: " + average + "\n");

        // TODO 13: Cetak array 2 dimensi
        System.out.println("TODO 13: Cetak array 2D");
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        for (int[] row : matrix) {
            for (int col : row) {
                System.out.print(col + " ");
            }
            System.out.println();
        }
        System.out.println();

        // TODO 14: Hitung bilangan genap
        System.out.println("TODO 14: Hitung bilangan genap");
        int[] mixedNumbers = {12, 15, 18, 21, 24, 27, 30};
        int evenCount = 0;
        for (int num : mixedNumbers) {
            if (num % 2 == 0) {
                evenCount++;
            }
        }
        System.out.println("Jumlah bilangan genap: " + evenCount);
    }
}
