public class OperatorPrecedencePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operator Precedence
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * operator precedence, associativity, dan cara mengontrol urutan evaluasi.
         */

        // ===== PRECEDENCE OPERATOR ARITMATIKA =====
        System.out.println("=== PRECEDENCE OPERATOR ARITMATIKA ===");

        // Latihan 1: Precedence aritmatika dasar
        // - Buat variabel: a = 10, b = 5, c = 2
        int a = 10;
        int b = 5;
        int c = 2;
        // - Hitung hasil dari: a + b * c
        int hasil = a + b * c;
        // - Prediksi hasilnya terlebih dahulu, lalu hitung dan print
        // - Tambahkan komentar dengan prediksi vs hasil aktual
        // prediksinuya adalah hasilnya 20
        System.out.println("Hasilnya adalah : " + hasil);
        // - Hitung hasil dari: (a + b) * c
        int hasil1 = (a + b) * c;
        System.out.println("Hasil 1 adalah : " + hasil1);
        // - Bandingkan dengan hasil sebelumnya
        //yang pertama perkalian diselesaikan dulu, tetapi yang kedua penjumlahan diselesaikan dulu disebabkan penjumlaha berada didalalm kurung
        // - Hitung hasil dari: a * b + c / 2
        int hasil2 = a * b + c / 2;
        System.out.println("Hasil 2 adalah : " + hasil2);
        // - Jelaskan urutan operasi dalam komentar
        // perkalian, pembagian, penjumlahan, pengurangan
        // - Hitung hasil dari: a / b + c * 2
        int hasil3 = a / b + c * 2;
        System.out.println("Hasil 3 adalalh : " + hasil3);


        // ===== PRECEDENCE PERBANDINGAN DAN ARITMATIKA =====
        System.out.println("\n=== PRECEDENCE PERBANDINGAN DAN ARITMATIKA ===");

        // Latihan 2: Mencampur operator aritmatika dan perbandingan
        // - Buat variabel: x = 15, y = 10, z = 20
        int x = 15;
        int y = 10;
        int z = 20;
        // - Evaluasi: x + y > z - 5
        // - Uraikan urutan evaluasi dalam komentar
        // 1. Hitung x + y = 25
        // 2. Hitung z - 5 = 15
        // 3. Bandingkan 25 > 15 -> true
        boolean evaluasi1 = x + y > z - 5;
        System.out.println("x + y > z - 5 = " + evaluasi1);


        // - Evaluasi: x > y + z / 4
        // - Jelaskan operasi mana yang terjadi lebih dulu
        // 1. z / 4 = 20 / 4 = 5
        // 2. y + 5 = 10 + 5 = 15
        // 3. x > 15 -> 15 > 15 -> false
        boolean evaluasi2 = x > y + z / 4;
        System.out.println("x > y + z / 4 = " + evaluasi2);

        // - Evaluasi: (x + y) > (z - 5) && x < z
        // - Tunjukkan bagaimana tanda kurung mengubah evaluasi
        // 1. (x + y) = 25
        // 2. (z - 5) = 15
        // 3. (25 > 15) = true
        // 4. (x < z) = (15 < 20) = true
        // 5. true && true = true
        boolean evaluasi3 = (x + y) > (z - 5) && x < z;
        System.out.println("(x + y) > (z - 5) && x < z = " + evaluasi3);

        // - Buat ekspresi kompleks: x * 2 + y > z && y < x + 5
        // - Prediksi hasilnya, lalu verifikasi
        // 1. x * 2 = 30
        // 2. 30 + y = 40
        // 3. 40 > z (20) = true
        // 4. x + 5 = 20
        // 5. y < 20 -> 10 < 20 = true
        // 6. true && true = true
        boolean evaluasi4 = x * 2 + y > z && y < x + 5;
        System.out.println("x * 2 + y > z && y < x + 5 : " + evaluasi4);


        // ===== PRECEDENCE OPERATOR LOGIKA =====
        System.out.println("\n=== PRECEDENCE OPERATOR LOGIKA ===");

        // Latihan 3: Memahami precedence operator logika
        // - Buat variabel boolean: p = true, q = false, r = true
        boolean p = true;
        boolean q = false;
        boolean r = true;

        // - Evaluasi: p && q || r
        // - Jelaskan mengapa && memiliki precedence lebih tinggi dari ||
        // 1. p && q = true && false = false
        // 2. false || r = false || true = true
        boolean eval1 = p && q || r;
        System.out.println("p && q || r = " + eval1);

        // - Evaluasi: p || q && r
        // - Bandingkan dengan hasil sebelumnya
        // 1. q && r = false && true = false
        // 2. p || false = true || false = true
        boolean eval2 = p || q && r;
        System.out.println("p || q && r = " + eval2);

        // - Evaluasi: !p && q || r
        // - Tunjukkan bagaimana NOT (!) memiliki precedence tertinggi
        // 1. !p = !true = false
        // 2. false && q = false && false = false
        // 3. false || r = false || true = true
        boolean eval3 = !p && q || r;
        System.out.println("!p && q || r = " + eval3);

        // - Gunakan tanda kurung untuk mengubah evaluasi: p && (q || r)
        // - Bandingkan dengan p && q || r
        // 1. (q || r) = false || true = true
        // 2. p && true = true && true = true
        boolean eval4 = p && (q || r);
        System.out.println("p && (q || r) = " + eval4);

        // Bandingkan dengan p && q || r (eval1)
        System.out.println("p && q || r (tanpa kurung) = " + eval1);

        // ===== TIPE OPERATOR CAMPURAN =====
        System.out.println("\n=== TIPE OPERATOR CAMPURAN ===");

        // Nilai awal
        int num1 = 25;
        int num2 = 15;
        int num3 = 30;

        // Sub-ekspresi (untuk memudahkan penjelasan)
        int sum = num1 + num2;           // 25 + 15 = 40
        boolean A = sum > 30;            // 40 > 30 -> true
        int diff = num3 - num1;          // 30 - 25 = 5
        boolean B = diff < 10;           // 5 < 10 -> true
        boolean C = num2 > 10;           // 15 > 10 -> true

        // Ekspresi sesuai soal (tanpa kurung)
        boolean tanpaKurung = num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10;
        // Karena precedence: && dieksekusi sebelum ||,
        // ekspresi ekuivalen dengan: A || (B && C)
        System.out.println("Tanpa kurung: " + tanpaKurung);
        // Ekspresi dengan kurung (memaksa grouping berbeda)
        boolean denganKurung = (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10;
        // ekuivalen dengan: (A || B) && C
        System.out.println("Dengan kurung: " + denganKurung);
        // Tampilkan semua nilai intermediate agar jelas
        System.out.println("  sum = " + sum + " -> A (sum>30) = " + A);
        System.out.println("  diff = " + diff + " -> B (diff<10) = " + B);
        System.out.println("  C (num2>10) = " + C);

        // Contoh ketika hasil BEDA (ubah num2 supaya num2>10 = false)
        num2 = 10;
        A = (num1 + num2) > 30;          // 25 + 10 = 35 -> true
        B = (num3 - num1) < 10;          // 5 < 10 -> true
        C = num2 > 10;                   // 10 > 10 -> false
        boolean tanpaKurung_alt = num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10; // A || (B && C)
        boolean denganKurung_alt = (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10; // (A || B) && C
        System.out.println("\nContoh beda (num1=25, num2=10, num3=30):");
        System.out.println("  A = " + A + ", B = " + B + ", C = " + C);

        // Kasus 1: ++value * 2
        int value = 8;
        int result1 = ++value * 2;
        // Pre-increment (++value) dijalankan dulu → value = 9
        // Lalu 9 * 2 = 18
        System.out.println("++value * 2 = " + result1 + " (value akhir = " + value + ")");

        // Kasus 2: value++ * 2
        value = 8;
        int result2 = value++ * 2;
        // Post-increment (value++) → pakai nilai lama dulu (8) → 8 * 2 = 16
        // Baru setelah itu value naik jadi 9
        System.out.println("value++ * 2 = " + result2 + " (value akhir = " + value + ")");

        // Kasus 3: 2 * ++value
        value = 8;
        int result3 = 2 * ++value;
        // Pre-increment dijalankan dulu → value = 9
        // Lalu 2 * 9 = 18
        System.out.println("2 * ++value = " + result3 + " (value akhir = " + value + ")");

        // Kasus 4: -value + 10
        value = 8;
        int result4 = -value + 10;
        // Unary minus dievaluasi lebih dulu → -8
        // Lalu -8 + 10 = 2
        System.out.println("-value + 10 = " + result4 + " (value akhir = " + value + ")");


        // ===== PRECEDENCE OPERATOR ASSIGNMENT =====
        System.out.println("\\n=== PRECEDENCE OPERATOR ASSIGNMENT ===");

        // Latihan 6: Operator assignment dan precedence
        // - Buat variabel: a = 5, b = 10
        int i = 5;
        int j = 10;

        // - Evaluasi dan jelaskan: a += b * 2
        // - Tunjukkan bahwa aritmatika terjadi sebelum assignment
        i += j * 2;
        System.out.println("a += b * 2 : " + i);

        // - Reset a ke 5, lalu evaluasi: a *= b + 3
        i = 5;
        i *= j + 3;
        // - Jelaskan urutan evaluasi
        // 1. b + 3 dievaluasi dulu → 10 + 3 = 13
        // 2. a *= 13 → sama dengan a = a * 13 → 5 * 13 = 65

        // - Evaluasi: a = b > 5 ? b * 2 : b / 2
        // - Tunjukkan bagaimana ternary operator bekerja dengan assignment
        b = 10;
        a = b > 5 ? b * 2 : b / 2;
        // Urutan:
        // 1. Cek kondisi b > 5 → true (karena 10 > 5)
        // 2. Maka ekspresi yang dipilih = b * 2 = 20
        // 3. Assignment: a = 20
        System.out.println("a = b > 5 ? b * 2 : b / 2 : " + a);

        b = 4;
        a = b > 5 ? b * 2 : b / 2;
        // Urutan:
        // 1. Cek kondisi b > 5 → false (karena 4 > 5 salah)
        // 2. Maka ekspresi yang dipilih = b / 2 = 2
        // 3. Assignment: a = 2
        System.out.println("Jika b = 4 → a = b > 5 ? b * 2 : b / 2 : " + a);

        // ===== TANDA KURUNG DAN OVERRIDE PRECEDENCE =====
        System.out.println("\\n=== TANDA KURUNG DAN OVERRIDE PRECEDENCE ===");

        int s = 8;
        int t = 4;
        int u = 2;
        int v = 6;
        System.out.println("a=" + s + ", b=" + t + ", c=" + u + ", d=" + v);

        // ---------------------------
        // 1) a + b * c - d
        // ---------------------------
        int bc = b * c;                     // b * c
        int a_plus_bc = a + bc;             // a + (b*c)
        int expr1 = a_plus_bc - v;          // (a + b*c) - d
        System.out.println("\n1) a + b * c - d");
        System.out.println("   b * c = " + bc);
        System.out.println("   a + (b * c) = " + a_plus_bc);
        System.out.println("   (a + b * c) - d = " + expr1);

        // ---------------------------
        // 2) (a + b) * (c - d)
        // ---------------------------
        int a_plus_b = a + b;               // (a + b)
        int c_minus_d = c - v;              // (c - d)
        int expr2 = a_plus_b * c_minus_d;   // (a+b) * (c-d)
        System.out.println("\n2) (a + b) * (c - d)");
        System.out.println("   (a + b) = " + a_plus_b);
        System.out.println("   (c - d) = " + c_minus_d);
        System.out.println("   (a + b) * (c - d) = " + expr2);

        // Ringkasan perbandingan
        System.out.println("\nComparison:");
        System.out.println(" a + b * c - d = " + expr1);
        System.out.println(" (a + b) * (c - d) = " + expr2);

        // ---------------------------
        // 3) Logika: a > b && c < d || a == b
        // Precedence: && dievaluasi sebelum ||
        // Equivalent to: (a > b && c < d) || (a == b)
        // ---------------------------
        boolean leftAnd = (a > b) && (c < v);
        boolean expr3 = leftAnd || (a == b);
        System.out.println("\n3) a > b && c < d || a == b");
        System.out.println("   a > b = " + (a > b) + ", c < d = " + (c < v));
        System.out.println("   (a > b && c < d) = " + leftAnd);
        System.out.println("   a == b = " + (a == b));
        System.out.println("   Final = (a>b && c<d) || (a==b) -> " + expr3);

        // ---------------------------
        // 4) a > b && (c < d || a == b)
        // Penekanan dengan tanda kurung mengubah urutan evaluasi
        // ---------------------------
        boolean innerOr = (c < v) || (a == b);
        boolean expr4 = (a > b) && innerOr;
        System.out.println("\n4) a > b && (c < d || a == b)");
        System.out.println("   (c < d) = " + (c < v) + ", (a == b) = " + (a == b));
        System.out.println("   (c < d || a == b) = " + innerOr);
        System.out.println("   a > b = " + (a > b));
        System.out.println("   Final = a > b && (c<d || a==b) -> " + expr4);

        System.out.println("\nObservation: Untuk nilai sekarang keduanya menghasilkan " + expr3 + ".");

        // Contoh nilai yang menghasilkan PERBEDAAN hasil ketika tanda kurung dipakai
        int Aa = 4, Bb = 4, Cc = 10, Dd = 6;
        boolean example1 = (Aa > Bb && Cc < Dd) || (Aa == Bb);
        boolean example2 = (Aa > Bb) && (Cc < Dd || Aa == Bb);
        System.out.println("\nContoh perbedaan (A=4, B=4, C=10, D=6):");
        System.out.println(" (A>B && C<D) || A==B -> " + example1 + "  (penjelasan: false || true -> true)");
        System.out.println(" A>B && (C<D || A==B) -> " + example2 + "  (penjelasan: false && true -> false)");

        // ---------------------------
        // 5) Nested complex example:
        // ((a + b) * c) / (d - 2) > (a - b)
        // Tunjukkan step-by-step
        // ---------------------------
        System.out.println("\n5) Nested complex: ((a + b) * c) / (d - 2) > (a - b)");
        int step1 = (a + b) * c;   // ((a+b)*c)
        int step2 = v - 2;        // (d - 2)
        int division = step1 / step2; // integer division
        int rhs = a - b;          // (a - b)
        boolean complex = division > rhs;
        System.out.println("   (a + b) = " + (a + b));
        System.out.println("   ((a + b) * c) = " + step1);
        System.out.println("   (d - 2) = " + step2);
        System.out.println("   ((a+b)*c)/(d-2) = " + division + "  (integer division)");
        System.out.println("   (a - b) = " + rhs);
        System.out.println("   => " + division + " > " + rhs + " = " + complex);

        System.out.println("\n=== SELESAI ===");
    }
}