public class UnaryOperatorsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Unary Operators
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * unary operators, terutama perbedaan antara pre dan post increment/decrement.
         */

        // ===== OPERATOR INCREMENT DAN DECREMENT =====
        System.out.println("=== OPERATOR INCREMENT DAN DECREMENT ===");

        // Latihan 1: Increment dan decrement dasar
        // - Buat variabel 'counter' dengan nilai 5
        int counter = 5;
        // - Gunakan pre-increment (++counter) dan print hasilnya counter++;
        System.out.println("Pre-increament : " + (++counter));
        // - Gunakan post-increment (counter++) dan print hasilnya
        System.out.println("Post-increament : " + (counter++));
        // - Reset counter ke 5, lalu gunakan pre-decrement (--counter) dan print hasilnya
        counter = 5;
        // - Gunakan post-decrement (counter--) dan print hasilnya
        System.out.println("Post-decrement : " + (counter--));



        // ===== PERILAKU PRE vs POST INCREMENT =====
        System.out.println("\n=== PERILAKU PRE vs POST INCREMENT ===");

        // Latihan 2: Pahami perbedaan antara pre dan post increment
        // - Buat dua variabel: a = 10, b = 10
        int a = 10;
        int b = 10;
        // - Buat variabel 'result1' dan assign nilai dari ++a (pre-increment)
        int result1 = ++a;
        // - Print kedua 'a' dan 'result1' - amati nilainya
        System.out.println("a : " + a);
        System.out.println("result 1 : " + result1);
        // - Buat variabel 'result2' dan assign nilai dari b++ (post-increment)
        int result2 = b++;
        // - Print kedua 'b' dan 'result2' - amati nilainya
        System.out.println("result 2 : " + result2);
        System.out.println("b : " + b);
        // - Jelaskan dalam komentar apa yang Anda amati tentang perbedaannya
        // kalau menggunakan ++a nilainya akan bertambah dulu baru dipakai, jadi nilai a langsung jadi 11 dan result1 juga ikut 11
        // kalau menggunakan b++ nilainya akan dipakai dulu baru bertambah, jadi nilai b masih 10 sedangkan di result2 sudah bertambah jadi 11



        // ===== PERILAKU PRE vs POST DECREMENT =====
        System.out.println("\\n=== PERILAKU PRE vs POST DECREMENT ===");

        // Latihan 3: Pahami perbedaan antara pre dan post decrement
        // - Buat dua variabel: x = 8, y = 8
        int x = 8;
        int y = 8;
        // - Print nilai dari --x (pre-decrement) dan kemudian print x lagi
        System.out.println("Nilai --x : " + (--x));
        System.out.println("Nilai x : " + x);
        // - Print nilai dari y-- (post-decrement) dan kemudian print y lagi
        System.out.println("Nilai y-- : " + (y--));
        System.out.println("Nilai y : " + y);
        // - Tulis komentar yang menjelaskan kapan decrement terjadi pada setiap kasus
        // kalau menggunakan --x nilai x akan dikurangkan dulu baru dipakai, sehingga nilai --x dan x akan sama-sama 7
        // kalau menggunakan y-- nilai y akan dipakai dulu baru dikurangkan, sehingga nilai y adalah 8 dan y-- adalah 7



        // ===== UNARY PLUS DAN MINUS =====
        System.out.println("\n=== UNARY PLUS DAN MINUS ===");

        // Latihan 4: Berlatih operator unary plus dan minus
        // - Buat variabel integer positif 'positive' dengan nilai 42
        int positive = 42;
        // - Buat variabel integer negatif 'negative' menggunakan operator unary minus pada positive
        int negative = -positive;
        // - Buat variabel 'backToPositive' menggunakan unary minus pada negative (membuatnya positif lagi)
        int backToPositive = -negative;
        // - Print ketiga variabel tersebut
        System.out.println("Positive : " + positive);
        System.out.println("Negative : " + negative);
        System.out.println("Back To Positive : " + backToPositive);
        // - Demonstrasikan bahwa unary plus tidak mengubah nilai (buat variabel dengan +positive)
        int stillpositive = +positive;
        System.out.println("Still positive : " + stillpositive);



        // ===== OPERATOR BOOLEAN NOT =====
        System.out.println("\n=== OPERATOR BOOLEAN NOT ===");

        // Latihan 5: Berlatih operator boolean NOT
        // - Buat variabel boolean 'isReady' dengan nilai true
        boolean isReady = true;
        // - Buat boolean lain 'isNotReady' menggunakan operator NOT (!) pada isReady
        boolean isNotReady = !isReady;
        // - Print kedua variabel
        System.out.println("Is Ready : " + isReady );
        System.out.println("Is Not Ready : " + isNotReady);
        // - Buat ekspresi boolean yang mengecek apakah suatu angka TIDAK sama dengan nol
        int number = 0;
        boolean isNotZero = (number != 0);
        // Gunakan angka apapun dan print hasilnya
        System.out.println("apakah angka tidak sama dengan 0 : " + isNotZero);
        // - Rangkai beberapa operator NOT: buat variabel dengan !!isReady dan amati hasilnya
        boolean doublenot =!!isReady;
        System.out.println("!!Is Ready : " + doublenot);



        // ===== APLIKASI PRAKTIS =====
        System.out.println("\\n=== APLIKASI PRAKTIS ===");

        // Latihan 6: Gunakan unary operators dalam skenario praktis
        // - Buat variabel 'attempts' dimulai dari 0
        int attempts = 0;
        // - Simulasikan tiga percobaan login yang gagal dengan increment 'attempts' setiap kali
        // Print "Attempt: " + attempts setelah setiap increment
        attempts++;
        System.out.println("Attempt : " + attempts);
        attempts++;
        System.out.println("Attempt : " + attempts);
        attempts++;
        System.out.println("Attempt : " + attempts);
        // - Buat variabel 'lives' dimulai dari 3
        int lives = 3;
        // - Simulasikan kehilangan nyawa dalam game dengan decrement 'lives'
        // Print "Lives remaining: " + lives setelah setiap decrement
        lives--;
        System.out.println("Live Remaining : " + lives);
        lives--;
        System.out.println("Live Remaining : " + lives);
        lives--;
        System.out.println("Live Remaining : " + lives);



        // Latihan 7: Loop counters dengan increment/decrement
        // - Gunakan while loop yang berjalan 5 kali menggunakan post-increment
        // Buat variabel 'i' dimulai dari 1, kondisi: i <= 5, increment: i++
        // Print loop counter setiap iterasi
        int i = 1;
        while (i <= 5){
            System.out.println("Loop Counter(i) : " + i);
            i++;
        }
        // - Gunakan while loop yang menghitung mundur dari 3 ke 1 menggunakan post-decrement
        // Buat variabel 'countdown' dimulai dari 3, kondisi: countdown > 0, decrement: countdown--
        // Print "Countdown: " + countdown setiap iterasi
        int countdown = 3;
        while (countdown > 0){
            System.out.println("Countdown : " + countdown);
            countdown--;
        }



        // ===== SKENARIO MENANTANG =====
        System.out.println("\n=== SKENARIO MENANTANG ===");

        // Latihan 8: Skenario increment/decrement kompleks
        // - Buat variabel 'value' dengan nilai awal 5
        int value = 5;
        // - Hitung dan simpan hasil dari: value++ + ++value
        // Print kedua hasil dan nilai akhir dari 'value'
        int resultA = value++ + ++value;
        System.out.println("Value++ + ++value : " + resultA);
        System.out.println("Nilai akhir value : " + value);

        // - Reset value ke 5, lalu hitung: --value + value--
        value = 5;
        // Print kedua hasil dan nilai akhir dari 'value'
        int resultB = --value + value--;
        System.out.println("--Value + value-- : " + resultB);
        System.out.println("Nilai akhir value : " + value);
        // - Prediksi hasilnya sebelum menjalankan dan tambahkan komentar dengan prediksi Anda
        //Hasil (value++ + ++value): 12
        //Nilai akhir value: 7
        //Hasil (--value + value--): 8
        //Nilai akhir value: 3

        // Latihan 9: Increment/Decrement dengan pemanggilan method
        // - Buat variabel 'score' dengan nilai 10
        int score = 10;
        // - Print hasil dari Math.max(++score, 12)
        System.out.println("Math.max(++score, 12 = " + (Math.max(++score, 12)));
        // Kemudian print nilai score saat ini
        System.out.println("Score : " + score);
        // - Reset score ke 10, lalu print hasil dari Math.max(score++, 12)
        score = 10;
        System.out.println("Math.max(score++, 12 = " + (Math.max(score++, 12)));
        // Kemudian print nilai score saat ini
        System.out.println("Nilai Saat ini : " + score);
        // - Komentari perbedaan perilaku yang Anda amati
        //Pada ++score, nilai score dinaikkan dulu (jadi 11), lalu dipakai dalam Math.max
        //Pada score++, nilai lama (10) yang dipakai dalam Math.max, baru setelah itu score naik jadi 11
        //Jadi hasil Math.max bisa berbeda kalau perbandingan dengan angka lain lebih dekat
    }
}