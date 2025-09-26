/**
 * Hands-On Practice: Jump Statements (Break and Continue)
 *
 * LEARNING OBJECTIVES:
 * 1. Understand break statement usage and behavior
 * 2. Learn continue statement for skipping iterations
 * 3. Practice controlling loop flow with jump statements
 *
 * INSTRUCTIONS:
 * 1. Complete all TODO exercises below
 * 2. Run the program to test your solutions
 * 3. Observe how break and continue affect loop execution
 */

public class JumpStatementsPractice {
    public static void main(String[] args) {
        System.out.println("=== LATIHAN JUMP STATEMENTS ===\n");

        // TODO 1: Break saat kondisi tertentu
        System.out.println("TODO 1: Break ketika angka = 8");
        for (int i = 1; i <= 20; i++) {
            if (i == 8) {
                break; // hentikan loop
            }
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // TODO 2: Continue untuk skip angka genap
        System.out.println("TODO 2: Skip angka genap (cetak ganjil saja)");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                continue; // lewati angka genap
            }
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // TODO 3: Cari angka negatif pertama
        System.out.println("TODO 3: Cari angka negatif pertama");
        int[] numbers = {5, 8, 12, -3, 7, -1, 9};
        for (int n : numbers) {
            if (n < 0) {
                System.out.println("Angka negatif pertama: " + n);
                break;
            }
        }
        System.out.println();

        // TODO 4: Skip kelipatan 3
        System.out.println("TODO 4: Skip kelipatan 3");
        for (int i = 1; i <= 15; i++) {
            if (i % 3 == 0) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // TODO 5: Break saat jumlah >= 50
        System.out.println("TODO 5: Tambah sampai jumlah >= 50");
        int[] values = {10, 15, 8, 12, 20, 7, 5};
        int sum = 0;
        for (int v : values) {
            sum += v;
            if (sum >= 50) {
                break;
            }
        }
        System.out.println("Jumlah akhir: " + sum + "\n");

        // TODO 6: Cetak hanya konsonan
        System.out.println("TODO 6: Cetak hanya konsonan dari 'programming'");
        String word = "programming";
        for (char c : word.toCharArray()) {
            if ("aeiou".indexOf(c) != -1) {
                continue; // skip huruf vokal
            }
            System.out.print(c + " ");
        }
        System.out.println("\n");

        // TODO 7: Nested loop dengan break
        System.out.println("TODO 7: Cari pasangan pertama i*j > 15");
        boolean found = false;
        for (int i = 1; i <= 5 && !found; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i * j > 15) {
                    System.out.println("Ditemukan pasangan: i=" + i + ", j=" + j);
                    found = true;
                    break; // keluar dari loop dalam
                }
            }
        }
        System.out.println();

        // TODO 8: Continue untuk string pendek
        System.out.println("TODO 8: Cetak hanya string panjang (>=5)");
        String[] words = {"Hi", "Hello", "Java", "Programming", "Code", "Loop"};
        for (String w : words) {
            if (w.length() < 5) {
                continue;
            }
            System.out.print(w + " ");
        }
        System.out.println("\n");

        // TODO 9: Break saat ketemu "Java"
        System.out.println("TODO 9: Cari 'Java' dan break");
        String[] languages = {"Python", "C++", "Java", "JavaScript", "Go"};
        int index = -1;
        for (int i = 0; i < languages.length; i++) {
            if (languages[i].equals("Java")) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            System.out.println("'Java' ditemukan di index: " + index);
        }
        System.out.println();

        // TODO 10: Skip nilai 0
        System.out.println("TODO 10: Hitung rata-rata (skip nilai 0)");
        int[] scores = {85, 0, 92, 78, 0, 96, 87};
        int total = 0;
        int count = 0;
        for (int s : scores) {
            if (s == 0) {
                continue;
            }
            total += s;
            count++;
        }
        double average = (count > 0) ? (double) total / count : 0;
        System.out.println("Rata-rata (tanpa 0): " + average + "\n");

        // TODO 11: Labeled break
        System.out.println("TODO 11: Labeled break contoh");
        outerLoop:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    break outerLoop; // keluar dari loop luar
                }
                System.out.println("i=" + i + ", j=" + j);
            }
        }
        System.out.println();

        // TODO 12: Continue jika habis dibagi 2 dan 3
        System.out.println("TODO 12: Skip angka habis dibagi 2 dan 3");
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0 && i % 3 == 0) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // TODO 13: Stop ketika "quit"
        System.out.println("TODO 13: Proses sampai perintah 'quit'");
        String[] commands = {"start", "continue", "process", "quit", "end"};
        for (String cmd : commands) {
            if (cmd.equals("quit")) {
                System.out.println("Perintah 'quit' ditemukan, stop.");
                break;
            }
            System.out.println("Memproses: " + cmd);
        }
        System.out.println();

        // TODO 14: Logika skip kompleks
        System.out.println("TODO 14: Skip kelipatan 5, stop jika >25");
        for (int i = 1; i <= 30; i++) {
            if (i % 5 == 0) {
                continue; // skip kelipatan 5
            }
            if (i > 25) {
                break; // stop jika lebih dari 25
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
