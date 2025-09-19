public class MathOperationsPractice {
        public static void main(String[] args) {
            /*
             * PRAKTIK HANDS-ON: Operasi Matematika
             *
             * Instruksi: Lengkapi semua latihan di bawah ini untuk berlatih
             * operator aritmatika dan memahami berbagai operasi numerik.
             */

            // ===== OPERATOR ARITMATIKA DASAR =====
            System.out.println("=== OPERATOR ARITMATIKA DASAR ===");

            // Latihan 1: Berlatih operasi aritmatika dasar
            // - Deklarasikan dua integer: num1 = 25, num2 = 4
            int num1 = 25;
            int num2 = 4;

            // - Hitung dan simpan hasil penjumlahan num1 dan num2
            int hasilPenjumlahan = num1 + num2;

            // - Hitung dan simpan hasil pengurangan num1 dan num2
            int hasilPengurangan = num1 - num2;

            // - Hitung dan simpan hasil perkalian num1 dan num2
            int hasilPerkalian = num1 * num2;

            // - Hitung dan simpan hasil pembagian num1 dibagi num2 (pembagian integer)
            int hasilPembagian = num1 / num2;

            // - Hitung dan simpan sisa bagi num1 dibagi num2 (modulus)
            int hasilModulus = num1 % num2;

            // - Print semua hasil dengan label yang deskriptif
            System.out.println("Penjumlahan: " + hasilPenjumlahan);
            System.out.println("Pengurangan: " + hasilPengurangan);
            System.out.println("Pekalian: " + hasilPerkalian);
            System.out.println("Pembagian : " + hasilPembagian);
            System.out.println("Modulus: " + hasilModulus);


            // ===== PEMBAGIAN INTEGER VS FLOATING-POINT =====
            System.out.println("\\n=== PEMBAGIAN INTEGER VS FLOATING-POINT ===");

            // Latihan 2: Jelajahi berbagai jenis pembagian
            // - Lakukan pembagian integer: 17 / 5 dan simpan hasilnya
            int pembagianInterger = 17 / 5;
            // - Lakukan pembagian floating-point: 17.0 / 5 dan simpan hasilnya
            double pembagianDoubleLangsung = 17.0 / 5;
            // - Konversi integer ke double sebelum pembagian: (double)17 / 5 dan simpan hasilnya
            double pembagianDoublecast = (double)17 / 5;
            // - Print ketiga hasil pembagian dan amati perbedaannya
            System.out.println("Pembagian integer 17 / 5  :" + pembagianInterger);
            System.out.println("Pembagian double 17.0 / 5  :" + pembagianDoubleLangsung);
            System.out.println("Pembagian dengan cast 17 / 5  :" + pembagianDoublecast);

            // ===== KALKULASI PRAKTIS =====
            System.out.println("\\n=== KALKULASI PRAKTIS ===");

            // Latihan 3: Selesaikan masalah dunia nyata menggunakan operator aritmatika
            // - Hitung luas persegi panjang dengan panjang 12.5 dan lebar 8.3
            double panjang = 12.5;
            double lebar = 8.3;
            double luasPersegiPanjang = panjang * lebar;

            // - Hitung keliling persegi panjang yang sama
            double kelilingPersegiPanjang = 2 * (panjang + lebar);

            // - Hitung total harga: 3 barang dengan harga $15.99 masing-masing, dengan pajak 8%
            double hargaBarang = 15.99;
            int jumlahBarang = 3;
            double pajak = 8;
            double totalSebelumPajak = hargaBarang * jumlahBarang;
            double totalSetelahPajak = totalSebelumPajak + (totalSebelumPajak * pajak);

            // - Konversi suhu dari Celsius ke Fahrenheit menggunakan rumus: F = (C * 9/5) + 32
            // Gunakan Celsius = 25
            double celcius = 25.0;
            double fahrenheit = (celcius * 9/5) + 32;

            // - Hitung berapa minggu penuh dalam 50 hari dan berapa hari sisanya
            int hari = 50;
            int minggu = hari / 7;
            int sisaHari = hari % 7;


            // - Print semua kalkulasi dengan label dan format yang sesuai

            // ===== KALKULASI KOMPLEKS =====
            System.out.println("\\n=== KALKULASI KOMPLEKS ===");

            // Latihan 4: Berlatih ekspresi matematika yang kompleks
            // - Hitung jarak menggunakan rumus: jarak = kecepatan * waktu
            // Gunakan kecepatan = 65.5 km/jam dan waktu = 2.75 jam

            // - Hitung bunga majemuk menggunakan rumus sederhana: jumlah = pokok * (1 + suku_bunga) ^ waktu
            // Gunakan Math.pow() untuk perpangkatan
            // pokok = 1000, suku_bunga = 0.05 (5%), waktu = 3 tahun

            // - Hitung rata-rata dari lima nilai ujian: 85, 92, 78, 96, 88

            // - Print semua hasil dengan format yang proper (pertimbangkan menggunakan String.format())
        }
    }


