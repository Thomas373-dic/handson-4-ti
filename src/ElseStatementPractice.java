/**
 * Hands-On Practice: If-Else Statement
 *
 * LEARNING OBJECTIVES:
 * 1. Understand if-else statement syntax
 * 2. Practice handling both true and false conditions
 * 3. Learn to provide alternative actions
 *
 * INSTRUCTIONS:
 * 1. Complete all TODO exercises below
 * 2. Run the program to test your solutions
 * 3. Try changing values to test both conditions
 */

/**
 * Latihan: If-Else Statement (Percabangan Sederhana)
 *
 * TUJUAN BELAJAR:
 * 1. Memahami sintaks if-else
 * 2. Melatih penanganan kondisi true/false
 * 3. Memberi aksi alternatif
 */

public class ElseStatementPractice {
    public static void main(String[] args) {
        System.out.println("=== LATIHAN IF-ELSE STATEMENT ===\n");

        // 1. Cek Umur
        int umur = 16;
        if (umur >= 18) {
            System.out.println("Dewasa");
        } else {
            System.out.println("Anak-anak");
        }

        // 2. Cek Suhu
        double suhu = 22.5;
        if (suhu > 25) {
            System.out.println("Cuaca Panas");
        } else {
            System.out.println("Cuaca Sejuk");
        }

        // 3. Validasi Password
        String sandi = "abc123";
        if (sandi.length() >= 8) {
            System.out.println("Password Valid");
        } else {
            System.out.println("Password Terlalu Pendek");
        }

        // 4. Cek Bilangan
        int angka = -5;
        if (angka > 0) {
            System.out.println("Bilangan Positif");
        } else {
            System.out.println("Bilangan Nol atau Negatif");
        }

        // 5. Evaluasi Nilai
        int nilai = 65;
        if (nilai >= 70) {
            System.out.println("Lulus");
        } else {
            System.out.println("Gagal");
        }

        // 6. Cek Ukuran Array
        String[] warna = {"merah", "biru", "hijau"};
        if (warna.length > 5) {
            System.out.println("Array Besar");
        } else {
            System.out.println("Array Kecil");
        }

        // 7. Perbandingan String
        String nama = "User";
        if (nama.equals("Admin")) {
            System.out.println("Selamat Datang Admin!");
        } else {
            System.out.println("Pengguna Biasa");
        }

        // 8. Cek Boolean
        boolean online = false;
        if (online) {
            System.out.println("Pengguna Sedang Online");
        } else {
            System.out.println("Pengguna Sedang Offline");
        }

        // 9. Kategori Skor
        int skor = 75;
        if (skor >= 80) {
            System.out.println("Sangat Baik");
        } else {
            System.out.println("Perlu Perbaikan");
        }

        // 10. Cek Diskon
        double totalBelanja = 85.50;
        if (totalBelanja >= 100) {
            System.out.println("Berhak Mendapatkan Diskon");
        } else {
            System.out.println("Tidak Ada Diskon");
        }
    }
}