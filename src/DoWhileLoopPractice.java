/**
 * Hands-On Practice: Do-While Loop
 *
 * LEARNING OBJECTIVES:
 * 1. Understand do-while loop syntax and behavior
 * 2. Learn difference between while and do-while
 * 3. Practice scenarios where code must run at least once
 *
 * INSTRUCTIONS:
 * 1. Complete all TODO exercises below
 * 2. Run the program to test your solutions
 * 3. Notice how do-while always executes at least once
 */

public class DoWhileLoopPractice {
    public static void main(String[] args) {
        System.out.println("=== LATIHAN DO-WHILE LOOP ===\n");

        // TODO 1: Hitung 1 sampai 5
        System.out.println("TODO 1: Hitung 1 sampai 5");
        int count = 1;
        do {
            System.out.print(count + " ");
            count++;
        } while (count <= 5);
        System.out.println("\n");

        // TODO 2: Simulasi Menu
        System.out.println("TODO 2: Simulasi Menu");
        int choice = 1;
        do {
            System.out.println("Menu: 1. Mulai  2. Keluar");
            choice = 2; // langsung keluar
        } while (choice != 2);
        System.out.println();

        // TODO 3: Simulasi Validasi Input
        System.out.println("TODO 3: Validasi Input");
        int inputValue = -1; // mulai tidak valid
        int attempts = 0;
        do {
            attempts++;
            if (inputValue < 1 || inputValue > 10) {
                System.out.println("Input tidak valid, coba lagi...");
                inputValue = 7; // ubah jadi valid
            }
        } while (inputValue < 1 || inputValue > 10);
        System.out.println("Input valid diterima: " + inputValue + " (percobaan: " + attempts + ")");
        System.out.println();

        // TODO 4: Jalankan minimal sekali
        System.out.println("TODO 4: Tetap jalan walau kondisi salah");
        boolean condition = false;
        do {
            System.out.println("Kode ini jalan minimal sekali walau condition = false");
        } while (condition);
        System.out.println();

        // TODO 5: Jumlah sampai ketemu 0
        System.out.println("TODO 5: Jumlahkan sampai ketemu 0");
        int[] numbers = {5, 3, 8, 2, 0, 7, 1};
        int index = 0;
        int sum = 0;
        do {
            sum += numbers[index];
            index++;
        } while (numbers[index - 1] != 0);
        System.out.println("Jumlah sebelum 0: " + sum);
        System.out.println();

        // TODO 6: Balik angka
        System.out.println("TODO 6: Balik angka 12345");
        int number = 12345;
        int reversed = 0;
        do {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        } while (number > 0);
        System.out.println("Hasil dibalik: " + reversed);
        System.out.println();

        // TODO 7: Cari karakter
        System.out.println("TODO 7: Cari 'a' di 'programming'");
        String text = "programming";
        int charIndex = 0;
        char target = 'a';
        do {
            if (text.charAt(charIndex) == target) {
                break;
            }
            charIndex++;
        } while (charIndex < text.length());
        System.out.println("Ditemukan 'a' pada index: " + charIndex);
        System.out.println();

        // TODO 8: Hitung Mundur
        System.out.println("TODO 8: Hitung mundur dari 5");
        int timer = 5;
        do {
            System.out.print(timer + " ");
            timer--;
        } while (timer > 0);
        System.out.println("\nGo!");
        System.out.println();

        // TODO 9: Simulasi Percobaan Password
        System.out.println("TODO 9: Simulasi password");
        String correctPassword = "secret123";
        String enteredPassword = "wrong"; // mulai salah
        int attemptCount = 0;
        int maxAttempts = 3;
        do {
            attemptCount++;
            System.out.println("Percobaan ke-" + attemptCount + ": Password salah!");
            enteredPassword = correctPassword; // akhirnya benar
        } while (!enteredPassword.equals(correctPassword) && attemptCount < maxAttempts);
        if (enteredPassword.equals(correctPassword)) {
            System.out.println("Password benar!");
        } else {
            System.out.println("Gagal login!");
        }
        System.out.println();

        // TODO 10: Penyelesaian Level Game
        System.out.println("TODO 10: Penyelesaian level game");
        int currentLevel = 1;
        int targetLevel = 5;
        do {
            System.out.println("Level " + currentLevel + " selesai!");
            currentLevel++;
        } while (currentLevel <= targetLevel);
        System.out.println("Semua level selesai!");
    }
}
