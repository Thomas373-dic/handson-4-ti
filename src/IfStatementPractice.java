/**
 * Hands-On Practice: If Statement
 *
 * LEARNING OBJECTIVES:
 * 1. Understand basic if statement syntax
 * 2. Practice writing conditions using comparison operators
 * 3. Learn to make decisions based on conditions
 *
 * INSTRUCTIONS:
 * 1. Complete all TODO exercises below
 * 2. Run the program to test your solutions
 * 3. Experiment with different values
 */

public class IfStatementPractice {
    public static void main(String[] args) {
        System.out.println("=== LATIHAN IF STATEMENT ===\n");

        // 1. Verifikasi Umur
        int umur = 20;
        if (umur >= 18) {
            System.out.println("Kamu berhak memilih!");
        }

        // 2. Kekuatan Password
        String sandi = "mypassword123";
        if (sandi.length() >= 8) {
            System.out.println("Password cukup kuat!");
        }

        // 3. Cek Nilai
        char nilai = 'A';
        if (nilai == 'A') {
            System.out.println("Nilai sangat baik!");
        }

        // 4. Tanda Bilangan
        int angka = 15;
        if (angka > 0) {
            System.out.println("Bilangan positif!");
        }

        // 5. Cek Suhu
        double suhu = 32.5;
        if (suhu > 30) {
            System.out.println("Hari ini panas!");
        }

        // 6. Panjang Array
        int[] angkaArray = {1, 2, 3, 4, 5};
        if (angkaArray.length > 3) {
            System.out.println("Array punya elemen cukup!");
        }

        // 7. Cek String
        String nama = "John";
        if (nama.equals("John")) {
            System.out.println("Halo John!");
        }

        // 8. Cek Boolean
        boolean mahasiswaAktif = true;
        if (mahasiswaAktif) {
            System.out.println("Mahasiswa sedang aktif!");
        }

        // 9. Rentang Skor
        int skor = 85;
        if (skor >= 80 && skor <= 100) {
            System.out.println("Skor tinggi tercapai!");
        }

        // 10. Kondisi Kompleks
        double ipk = 3.7;
        int usiaMahasiswa = 22;
        if (ipk >= 3.5 && usiaMahasiswa <= 25) {
            System.out.println("Berhak mendapatkan beasiswa!");
        }
    }
}