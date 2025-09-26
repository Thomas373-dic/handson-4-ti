/**
 * Hands-On Practice: Ternary Operator
 *
 * LEARNING OBJECTIVES:
 * 1. Understand ternary operator syntax
 * 2. Practice writing concise conditional expressions
 * 3. Learn when to use ternary vs if-else
 *
 * INSTRUCTIONS:
 * 1. Complete all TODO exercises below
 * 2. Run the program to test your solutions
 * 3. Compare ternary operator with equivalent if-else
 */

public class TernaryOperatorPractice {
    public static void main(String[] args) {
        System.out.println("=== LATIHAN OPERATOR TERNARY ===\n");

        // 1. Status Umur
        int umur = 20;
        String statusUmur = (umur >= 18) ? "Dewasa" : "Anak-anak";
        System.out.println("Status umur: " + statusUmur);

        // 2. Tanda Bilangan
        int angka = -5;
        String tandaAngka = (angka > 0) ? "Positif" : "Non-positif";
        System.out.println("Tanda angka: " + tandaAngka);

        // 3. Nilai Lulus / Gagal
        int nilai = 85;
        String hasil = (nilai >= 70) ? "Lulus" : "Gagal";
        System.out.println("Hasil: " + hasil);

        // 4. Deskripsi Suhu
        double suhu = 22.5;
        String deskripsiSuhu = (suhu > 25) ? "Panas" : "Sejuk";
        System.out.println("Suhu: " + deskripsiSuhu);

        // 5. Ganjil atau Genap
        int bilangan = 15;
        String ganjilGenap = (bilangan % 2 == 0) ? "Genap" : "Ganjil";
        System.out.println("Bilangan adalah: " + ganjilGenap);

        // 6. Diskon
        double totalBelanja = 150.0;
        double diskon = (totalBelanja >= 100) ? 10 : 0;
        System.out.println("Diskon: Rp" + diskon);

        // 7. Panjang String
        String teks = "Hello World";
        String statusPanjang = (teks.length() > 5) ? "Panjang" : "Pendek";
        System.out.println("Panjang string: " + statusPanjang);

        // 8. Nilai Maksimum Dua Angka
        int a = 25;
        int b = 30;
        int maksimum = (a > b) ? a : b;
        System.out.println("Maksimum: " + maksimum);

        // 9. Nilai Absolut
        int nilaiAsli = -42;
        int nilaiAbsolut = (nilaiAsli >= 0) ? nilaiAsli : -nilaiAsli;
        System.out.println("Nilai absolut: " + nilaiAbsolut);

        // 10. Ternary Bersarang (Nested)
        int nilaiUjian = 88;
        String grade = (nilaiUjian >= 90) ? "A" : (nilaiUjian >= 80) ? "B" : "C";
        System.out.println("Grade: " + grade);

        // 11. Boolean ke String
        boolean aktif = true;
        String statusAktif = (aktif) ? "Ya" : "Tidak";
        System.out.println("Aktif: " + statusAktif);

        // 12. Nilai Minimum dari Tiga Angka
        int x = 15, y = 8, z = 12;
        int minimum = (x < y) ? ((x < z) ? x : z) : ((y < z) ? y : z);
        System.out.println("Minimum: " + minimum);
    }
}
