/**
 * Hands-On Practice: Else If Statement
 *
 * LEARNING OBJECTIVES:
 * 1. Understand else if statement syntax
 * 2. Practice handling multiple conditions sequentially
 * 3. Learn to create decision chains
 *
 * INSTRUCTIONS:
 * 1. Complete all TODO exercises below
 * 2. Run the program to test your solutions
 * 3. Try different values to test all conditions
 */

public class ElseIfStatementPractice {
    public static void main(String[] args) {
        System.out.println("=== LATIHAN ELSE IF STATEMENT ===\n");

        // 1. Klasifikasi Nilai
        int nilai = 85;
        if (nilai >= 90) {
            System.out.println("Nilai A");
        } else if (nilai >= 80) {
            System.out.println("Nilai B");
        } else if (nilai >= 70) {
            System.out.println("Nilai C");
        } else {
            System.out.println("Nilai F");
        }

        // 2. Kategori Umur
        int umur = 25;
        if (umur < 13) {
            System.out.println("Anak-anak");
        } else if (umur < 20) {
            System.out.println("Remaja");
        } else if (umur < 60) {
            System.out.println("Dewasa");
        } else {
            System.out.println("Lansia");
        }

        // 3. Deskripsi Suhu
        double suhu = 18.5;
        if (suhu > 35) {
            System.out.println("Sangat Panas");
        } else if (suhu > 25) {
            System.out.println("Panas");
        } else if (suhu > 15) {
            System.out.println("Hangat");
        } else if (suhu > 5) {
            System.out.println("Sejuk");
        } else {
            System.out.println("Dingin");
        }

        // 4. Klasifikasi BMI
        double bmi = 22.5;
        if (bmi >= 30) {
            System.out.println("Obesitas");
        } else if (bmi >= 25) {
            System.out.println("Kelebihan berat badan");
        } else if (bmi >= 18.5) {
            System.out.println("Normal");
        } else {
            System.out.println("Kekurangan berat badan");
        }

        // 5. Jenis Hari
        int hari = 3; // 1=Minggu, 2=Senin, dst.
        if (hari == 1 || hari == 7) {
            System.out.println("Akhir Pekan");
        } else if (hari >= 2 && hari <= 6) {
            System.out.println("Hari Kerja");
        } else {
            System.out.println("Hari tidak valid");
        }

        // 6. Lampu Lalu Lintas
        String warnaLampu = "yellow";
        if (warnaLampu.equals("red")) {
            System.out.println("Berhenti");
        } else if (warnaLampu.equals("yellow")) {
            System.out.println("Hati-hati");
        } else if (warnaLampu.equals("green")) {
            System.out.println("Jalan");
        } else {
            System.out.println("Warna lampu tidak valid");
        }

        // 7. Diskon Belanja
        double totalBelanja = 750.0;
        if (totalBelanja >= 1000) {
            System.out.println("Diskon 20%");
        } else if (totalBelanja >= 500) {
            System.out.println("Diskon 10%");
        } else if (totalBelanja >= 100) {
            System.out.println("Diskon 5%");
        } else {
            System.out.println("Tidak ada diskon");
        }

        // 8. Kategori Kecepatan
        int kecepatan = 95;
        if (kecepatan > 120) {
            System.out.println("Sangat cepat");
        } else if (kecepatan > 80) {
            System.out.println("Cepat");
        } else if (kecepatan > 50) {
            System.out.println("Sedang");
        } else if (kecepatan > 0) {
            System.out.println("Lambat");
        } else {
            System.out.println("Berhenti");
        }

        // 9. Kekuatan Password
        String sandi = "mypassword";
        if (sandi.length() >= 12) {
            System.out.println("Sangat kuat");
        } else if (sandi.length() >= 8) {
            System.out.println("Kuat");
        } else if (sandi.length() >= 6) {
            System.out.println("Sedang");
        } else {
            System.out.println("Lemah");
        }

        // 10. Performa Siswa
        int nilaiSiswa = 88;
        int kehadiran = 90;
        if (nilaiSiswa >= 90 && kehadiran >= 95) {
            System.out.println("Sangat Baik");
        } else if (nilaiSiswa >= 80 && kehadiran >= 85) {
            System.out.println("Baik");
        } else if (nilaiSiswa >= 70 && kehadiran >= 75) {
            System.out.println("Cukup");
        } else {
            System.out.println("Perlu Perbaikan");
        }
    }
}