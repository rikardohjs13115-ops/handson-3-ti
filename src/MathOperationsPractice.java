public class MathOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Matematika
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk berlatih
         * operator aritmatika dan memahami berbagai operasi numerik.
         */

        // ===== OPERATOR ARITMATIKA DASAR =====
        System.out.println("\n=== OPERATOR ARITMATIKA DASAR ===");

        // Latihan 1: Berlatih operasi aritmatika dasar
        // - Deklarasikan dua integer: num1 = 25, num2 = 4
        int num1 = 25;
        int num2 = 4;
        // - Hitung dan simpan hasil penjumlahan num1 dan num2
        int hasiltambah = num1 + num2;
        // - Hitung dan simpan hasil pengurangan num1 dan num2
        int hasilkurang = num1 - num2;
        // - Hitung dan simpan hasil perkalian num1 dan num2
        int hasilkali = num1 * num2;
        // - Hitung dan simpan hasil pembagian num1 dibagi num2 (pembagian integer)
        int hasilbagi = num1 / num2;
        // - Hitung dan simpan sisa bagi num1 dibagi num2 (modulus)
        int sisa = num1 % num2;
        // - Print semua hasil dengan label yang deskriptif
        System.out.println("Hasil dari 25 + 4 = " + hasiltambah);
        System.out.println("Hasil dari 25 - 4 = " + hasilkurang);
        System.out.println("Hasil dari 25 * 4 = " + hasilkali);
        System.out.println("Hasil dari 25 / 4 = " + hasilbagi);
        System.out.println("Hasil dari 25 % 4 = " + sisa);

        // ===== PEMBAGIAN INTEGER VS FLOATING-POINT =====
        System.out.println("\n=== PEMBAGIAN INTEGER VS FLOATING-POINT ===");

        // Latihan 2: Jelajahi berbagai jenis pembagian
        // - Lakukan pembagian integer: 17 / 5 dan simpan hasilnya
        int hasilint = 17/5;
        // - Lakukan pembagian floating-point: 17.0 / 5 dan simpan hasilnya
        float hasilfloat = (float) 17.0/5;
        // - Konversi integer ke double sebelum pembagian: (double)17 / 5 dan simpan hasilnya
        double hasildouble = (double) 17/5;
        // - Print ketiga hasil pembagian dan amati perbedaannya
        System.out.println("Hasil dari 17:5 menggunakan integer = " + hasilint);
        System.out.println("Hasil dari 17:5 menggunakan float = " + hasilfloat);
        System.out.println("Hasil dari 17:5 menggunakan double = " + hasildouble);



        // ===== KALKULASI PRAKTIS =====
        System.out.println("\n=== KALKULASI PRAKTIS ===");
        // Latihan 3: Selesaikan masalah dunia nyata menggunakan operator aritmatika
        // - Hitung luas persegi panjang dengan panjang 12.5 dan lebar 8.3
        double panjang = 12.5;
        double lebar = 8.3;
        double luas = panjang*lebar;
        System.out.println("1. Luas persegi panjang =  " + luas);

        // - Hitung keliling persegi panjang yang sama
        double keliling = 2 * (panjang + lebar);
        System.out.println("2. Keliling persegi panjang = " + keliling);

        // - Hitung total harga: 3 barang dengan harga $15.99 masing-masing, dengan pajak 8%
        double barang1 = 15.99;
        double barang2 = 15.99;
        double barang3 = 15.99;
        double pajak = 8.0/100;
        double total = (barang1 * pajak) + (barang2 * pajak) + (barang3 * pajak);
        System.out.println("3. Total harga =  " + total);

        // - Konversi suhu dari Celsius ke Fahrenheit menggunakan rumus: F = (C * 9/5) + 32
        // Gunakan Celsius = 25
        int celcius = 25;
        int F = (celcius * 9/5) + 32;
        System.out.println("4. nilai fahreinheit dari 25 celcius = " + F + " Fahrenheit");

        // - Hitung berapa minggu penuh dalam 50 hari dan berapa hari sisanya
        int hari = 50;
        int minggupenuh = hari / 7;
        int sisahari = hari % 7;
        System.out.println("5. 50 hari = " + minggupenuh + " minggu, dan " + sisahari + " hari");

        // - Print semua kalkulasi dengan label dan format yang sesuai

        // ===== KALKULASI KOMPLEKS =====
        System.out.println("\n=== KALKULASI KOMPLEKS ===");

        // Latihan 4: Berlatih ekspresi matematika yang kompleks
        // - Hitung jarak menggunakan rumus: jarak = kecepatan * waktu
        // Gunakan kecepatan = 65.5 km/jam dan waktu = 2.75 jam
        double kecepatan = 65.5;
        double waktu = 2.75;
        double jarak = kecepatan * waktu;
        System.out.println("1. Jarak tempuh = " + jarak + " KM");

        // - Hitung bunga majemuk menggunakan rumus sederhana: jumlah = pokok * (1 + suku_bunga) ^ waktu
        // Gunakan Math.pow() untuk perpangkatan
        // pokok = 1000, suku_bunga = 0.05 (5%), waktu = 3 tahun
        double pokok = 1000;
        double sukuBunga = 0.05;
        int time = 3;
        double jumlah = pokok * Math.pow((1 + sukuBunga), time);
        System.out.println("2. Jumlah bunga majemuk = " + jumlah);

        // - Hitung rata-rata dari lima nilai ujian: 85, 92, 78, 96, 88
        int nilai1 = 85;
        int nilai2 = 92;
        int nilai3 = 78;
        int nilai4 = 96;
        int nilai5 = 88;
        int keseluruhannilai = nilai1 + nilai2 + nilai3 +nilai4 + nilai5;
        int banyaknilai = 5;
        double ratarata = (double) keseluruhannilai/banyaknilai;
        System.out.println("3. Nilai Rata-rata = " + ratarata);

        // - Print semua hasil dengan format yang proper (pertimbangkan menggunakan String.format())
    }
}