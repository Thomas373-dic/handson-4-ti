/**
 * Hands-On Practice: While Loop
 *
 * LEARNING OBJECTIVES:
 * 1. Understand while loop syntax and logic
 * 2. Practice loop control with conditions
 * 3. Learn to avoid infinite loops
 *
 * INSTRUCTIONS:
 * 1. Complete all TODO exercises below
 * 2. Run the program to test your solutions
 * 3. Make sure loops terminate properly
 */

public class WhileLoopPractice {
    public static void main(String[] args) {
        System.out.println("=== LATIHAN WHILE LOOP ===\n");

        // 1. Hitung dari 1 sampai 10
        System.out.println("TODO 1: Hitung 1 sampai 10");
        int count = 1;
        while (count <= 10) {
            System.out.print(count + " ");
            count++;
        }
        System.out.println("\n");

        // 2. Hitung mundur dari 10 ke 1
        System.out.println("TODO 2: Hitung mundur 10 ke 1");
        int countdown = 10;
        while (countdown >= 1) {
            System.out.print(countdown + " ");
            countdown--;
        }
        System.out.println("\n");

        // 3. Bilangan genap 2 sampai 20
        System.out.println("TODO 3: Bilangan genap 2 sampai 20");
        int evenNum = 2;
        while (evenNum <= 20) {
            System.out.print(evenNum + " ");
            evenNum += 2;
        }
        System.out.println("\n");

        // 4. Jumlah 1 sampai 100
        System.out.println("TODO 4: Jumlah 1 sampai 100");
        int i = 1;
        int sum = 0;
        while (i <= 100) {
            sum += i;
            i++;
        }
        System.out.println("Jumlah: " + sum + "\n");

        // 5. Faktorial 5
        System.out.println("TODO 5: Faktorial dari 5");
        int n = 5;
        int factorial = 1;
        int counter = 1;
        while (counter <= n) {
            factorial *= counter;
            counter++;
        }
        System.out.println("5! = " + factorial + "\n");

        // 6. Cari kelipatan pertama dari 3 dan 7
        System.out.println("TODO 6: Kelipatan pertama dari 3 dan 7");
        int number = 1;
        while (true) {
            if (number % 3 == 0 && number % 7 == 0) {
                System.out.println("Ditemukan: " + number);
                break;
            }
            number++;
        }
        System.out.println();

        // 7. Hitung huruf vokal
        System.out.println("TODO 7: Hitung huruf vokal dalam 'programming'");
        String text = "programming";
        int index = 0;
        int vowelCount = 0;
        while (index < text.length()) {
            char c = text.charAt(index);
            if ("aeiou".indexOf(c) != -1) {
                vowelCount++;
            }
            index++;
        }
        System.out.println("Jumlah vokal: " + vowelCount + "\n");

        // 8. Hitung 2 pangkat 8
        System.out.println("TODO 8: Hitung 2^8");
        int base = 2;
        int exponent = 8;
        int result = 1;
        int exp = 0;
        while (exp < exponent) {
            result *= base;
            exp++;
        }
        System.out.println("2^8 = " + result + "\n");

        // 9. Jumlah digit angka
        System.out.println("TODO 9: Jumlah digit pada 12345");
        int num = 12345;
        int digitSum = 0;
        while (num > 0) {
            digitSum += num % 10;
            num /= 10;
        }
        System.out.println("Jumlah digit: " + digitSum + "\n");

        // 10. Simulasi tebak angka
        System.out.println("TODO 10: Cari angka target 47");
        int target = 47;
        int guess = 1;
        int attempts = 0;
        while (guess != target) {
            guess++;
            attempts++;
        }
        System.out.println("Ditemukan " + target + " dalam " + attempts + " percobaan");
    }
}