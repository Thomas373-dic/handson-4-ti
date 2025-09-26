/**
 * Hands-On Practice: Switch Statement
 *
 * LEARNING OBJECTIVES:
 * 1. Understand switch statement syntax
 * 2. Practice using switch with different data types
 * 3. Learn when to use switch vs if-else if
 *
 * INSTRUCTIONS:
 * 1. Complete all TODO exercises below
 * 2. Run the program to test your solutions
 * 3. Try different values to test all cases
 */

/**
 * Hands-On Practice: Switch Statement
 *
 * LEARNING OBJECTIVES:
 * 1. Understand switch statement syntax
 * 2. Practice using switch with different data types
 * 3. Learn when to use switch vs if-else if
 *
 * INSTRUCTIONS:
 * 1. Complete all TODO exercises below
 * 2. Run the program to test your solutions
 * 3. Try different values to test all cases
 */

public class SwitchStatementPractice {
    public static void main(String[] args) {
        System.out.println("=== LATIHAN SWITCH STATEMENT ===\n");

        // 1. Hari dalam Minggu
        int nomorHari = 3;
        switch (nomorHari) {
            case 1: System.out.println("Senin"); break;
            case 2: System.out.println("Selasa"); break;
            case 3: System.out.println("Rabu"); break;
            case 4: System.out.println("Kamis"); break;
            case 5: System.out.println("Jumat"); break;
            case 6: System.out.println("Sabtu"); break;
            case 7: System.out.println("Minggu"); break;
            default: System.out.println("Hari tidak valid");
        }

        // 2. Nilai Huruf ke IPK
        char nilaiHuruf = 'B';
        switch (nilaiHuruf) {
            case 'A': System.out.println("IPK 4.0"); break;
            case 'B': System.out.println("IPK 3.0"); break;
            case 'C': System.out.println("IPK 2.0"); break;
            case 'D': System.out.println("IPK 1.0"); break;
            case 'F': System.out.println("IPK 0.0"); break;
            default: System.out.println("Nilai tidak valid");
        }

        // 3. Jumlah Hari dalam Bulan
        int bulan = 4;
        switch (bulan) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                System.out.println("31 hari"); break;
            case 4: case 6: case 9: case 11:
                System.out.println("30 hari"); break;
            case 2:
                System.out.println("28 atau 29 hari"); break;
            default:
                System.out.println("Bulan tidak valid");
        }

        // 4. Lampu Lalu Lintas
        String lampu = "yellow";
        switch (lampu) {
            case "red": System.out.println("Berhenti dan tunggu"); break;
            case "yellow": System.out.println("Bersiap untuk berhenti"); break;
            case "green": System.out.println("Jalan dengan hati-hati"); break;
            default: System.out.println("Sinyal tidak valid");
        }

        // 5. Operasi Kalkulator
        char operasi = '*';
        switch (operasi) {
            case '+': System.out.println("Operasi Penjumlahan"); break;
            case '-': System.out.println("Operasi Pengurangan"); break;
            case '*': System.out.println("Operasi Perkalian"); break;
            case '/': System.out.println("Operasi Pembagian"); break;
            default: System.out.println("Operasi tidak dikenal");
        }

        // 6. Musim berdasarkan Bulan
        int bulanMusim = 7;
        switch (bulanMusim) {
            case 12: case 1: case 2:
                System.out.println("Musim Dingin"); break;
            case 3: case 4: case 5:
                System.out.println("Musim Semi"); break;
            case 6: case 7: case 8:
                System.out.println("Musim Panas"); break;
            case 9: case 10: case 11:
                System.out.println("Musim Gugur"); break;
            default:
                System.out.println("Bulan tidak valid");
        }

        // 7. Rentang Nilai Ujian
        int nilaiUjian = 85;
        switch (nilaiUjian / 10) {
            case 10: case 9:
                System.out.println("Sangat Baik (Excellent)"); break;
            case 8:
                System.out.println("Baik Sekali (Very Good)"); break;
            case 7:
                System.out.println("Baik (Good)"); break;
            case 6:
                System.out.println("Cukup (Satisfactory)"); break;
            default:
                System.out.println("Perlu Perbaikan (Needs Improvement)");
        }

        // 8. Jenis Browser
        String browser = "chrome";
        switch (browser) {
            case "chrome": System.out.println("Browser Google Chrome"); break;
            case "firefox": System.out.println("Browser Mozilla Firefox"); break;
            case "safari": System.out.println("Browser Apple Safari"); break;
            case "edge": System.out.println("Browser Microsoft Edge"); break;
            default: System.out.println("Browser tidak dikenal");
        }

        // 9. Tingkat Prioritas
        int prioritas = 2;
        switch (prioritas) {
            case 1: System.out.println("Prioritas Kritis"); break;
            case 2: System.out.println("Prioritas Tinggi"); break;
            case 3: System.out.println("Prioritas Sedang"); break;
            case 4: System.out.println("Prioritas Rendah"); break;
            default: System.out.println("Prioritas tidak valid");
        }

        // 10. Jenis File berdasarkan Ekstensi
        String ekstensiFile = "png";
        switch (ekstensiFile) {
            case "jpg": case "png": case "gif":
                System.out.println("File Gambar"); break;
            case "mp4": case "avi": case "mkv":
                System.out.println("File Video"); break;
            case "txt": case "doc": case "pdf":
                System.out.println("File Dokumen"); break;
            default:
                System.out.println("Jenis file tidak dikenal");
        }
    }
}