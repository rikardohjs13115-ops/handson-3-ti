public class ComparisonOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Perbandingan
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * operator perbandingan dan memahami perilakunya dengan tipe data berbeda.
         */

        // ===== PERBANDINGAN NUMERIK DASAR =====
        System.out.println("=== PERBANDINGAN NUMERIK DASAR ===");

        int firstNum = 25;
        int secondNum = 18;
        // Bandingkan >
        System.out.println(firstNum + " > " + secondNum + " : " + (firstNum > secondNum));
        // Bandingkan <
        System.out.println(firstNum + " < " + secondNum + " : " + (firstNum < secondNum));
        // Bandingkan >=
        System.out.println(firstNum + " >= " + secondNum + " : " + (firstNum >= secondNum));
        // Bandingkan <=
        System.out.println(firstNum + " <= " + secondNum + " : " + (firstNum <= secondNum));
        // Bandingkan ==
        System.out.println(firstNum + " == " + secondNum + " : " + (firstNum == secondNum));
        // Bandingkan !=
        System.out.println(firstNum + " != " + secondNum + " : " + (firstNum != secondNum));


        // ===== PERBANDINGAN FLOATING-POINT =====
        System.out.println("\n=== PERBANDINGAN FLOATING-POINT ===");

        double price1 = 19.99;
        double price2 = 20.0;

        // Bandingkan harga mana yang lebih murah
        if (price1 < price2) {
            System.out.println("Price1 lebih murah daripada Price2.");
        } else if (price1 > price2) {
            System.out.println("Price2 lebih murah daripada Price1.");
        } else {
            System.out.println("Kedua harga sama.");
        }

        // Periksa apakah perbedaan harga kurang dari 1.0
        double difference = Math.abs(price1 - price2);
        System.out.println("Selisih harga: " + difference);
        System.out.println("Apakah selisih kurang dari 1.0? " + (difference < 1.0));

        // Contoh masalah presisi floating-point
        double sum = 0.1 + 0.2;
        double expected = 0.3;

        System.out.println("0.1 + 0.2 = " + sum);
        System.out.println("Apakah 0.1 + 0.2 == 0.3 ? " + (sum == expected));
        System.out.println("Perbedaan sebenarnya: " + Math.abs(sum - expected));


        // ===== PERBANDINGAN KARAKTER =====
        System.out.println("\n=== PERBANDINGAN KARAKTER ===");

        char letter1 = 'A';
        char letter2 = 'B';

        // Bandingkan 'A' dan 'B'
        System.out.println("Apakah 'A' < 'B'? " + (letter1 < letter2));
        // Penjelasan: dalam ASCII/Unicode, 'A' = 65 dan 'B' = 66 → jadi benar 'A' < 'B'.

        // Bandingkan huruf kecil dan huruf besar
        char lowerA = 'a'; // 97
        char upperA = 'A'; // 65
        System.out.println("Apakah 'a' > 'A'? " + (lowerA > upperA));
        // Hasilnya true karena huruf kecil ('a') punya kode ASCII lebih tinggi dari huruf besar ('A').

        // Periksa apakah karakter adalah digit
        char digit = '7';
        boolean isDigit = (digit >= '0' && digit <= '9');
        System.out.println("Apakah '7' adalah digit? " + isDigit);

        // Contoh lain: karakter non-digit
        char notDigit = 'x';
        boolean isNotDigit = (notDigit >= '0' && notDigit <= '9');
        System.out.println("Apakah 'x' adalah digit? " + isNotDigit);
        // ===== PERBANDINGAN STRING =====


        System.out.println("\n=== PERBANDINGAN STRING ===");

        // Dua variabel dengan isi sama
        String name1 = "Java";
        String name2 = "Java";

        // Dibandingkan dengan "=="
        System.out.println("name1 == name2 : " + (name1 == name2));
        // Hasilnya true karena String literal disimpan di String Pool → mereferensi objek yang sama.

        // Buat string baru dengan new
        String name3 = new String("Java");

        // Dibandingkan dengan "=="
        System.out.println("name1 == name3 : " + (name1 == name3));
        // Hasilnya false karena name3 membuat objek baru di heap, meskipun isinya sama.

        // Perbandingan isi string yang benar → pakai equals()
        System.out.println("name1.equals(name3) : " + name1.equals(name3));
        // Hasilnya true karena equals() membandingkan isi, bukan alamat objek.

        // Case-sensitive comparison
        String name4 = "java";
        System.out.println("name1.equals(name4) : " + name1.equals(name4));
        // Hasilnya false karena huruf besar/kecil dianggap berbeda.

        // Case-insensitive comparison
        System.out.println("name1.equalsIgnoreCase(name4) : " + name1.equalsIgnoreCase(name4));
        // Hasilnya true karena equalsIgnoreCase() mengabaikan perbedaan huruf besar/kecil.


        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        int grade = 85;
        int passingGrade = 60;
        int honorRoll = 90;

        // Apakah siswa lulus?
        boolean isPassing = grade >= passingGrade;
        System.out.println("Apakah siswa lulus? " + isPassing);

        // Apakah siswa masuk honor roll?
        boolean isHonorRoll = grade >= honorRoll;
        System.out.println("Apakah siswa masuk honor roll? " + isHonorRoll);

        // --- Verifikasi usia ---
        int age = 17;
        int drivingAge = 16;
        int votingAge = 18;
        int drinkingAge = 21;

        boolean canDrive = age >= drivingAge;
        boolean canVote = age >= votingAge;
        boolean canDrink = age >= drinkingAge;

        System.out.println("Usia siswa: " + age);
        System.out.println("Boleh mengemudi? " + canDrive);
        System.out.println("Boleh memilih? " + canVote);
        System.out.println("Boleh minum alkohol? " + canDrink);

        // Latihan 6: Skenario shopping dan discount
        int originalPrice = 100;
        int discountThreshold = 50;
        int customerAge = 65;
        int seniorAge = 60;

        // Periksa apakah memenuhi syarat diskon bulk
        boolean eligibleBulk = originalPrice > discountThreshold;
        System.out.println("Apakah memenuhi syarat diskon bulk? " + eligibleBulk);

        // Periksa apakah memenuhi syarat diskon senior
        boolean eligibleSenior = customerAge >= seniorAge;
        System.out.println("Apakah memenuhi syarat diskon senior? " + eligibleSenior);

        // Gabungkan kondisi (diskon akhir berlaku jika bulk ATAU senior)
        boolean eligibleFinal = eligibleBulk || eligibleSenior;
        System.out.println("Apakah pelanggan mendapat diskon akhir? " + eligibleFinal);


        // ===== PENGUJIAN BATAS =====
        System.out.println("\n=== PENGUJIAN BATAS ===");

        int score = 100;

        // Periksa apakah score valid (0 sampai 100)
        boolean validScore = (score >= 0) && (score <= 100);
        System.out.println("Score = " + score + " = Apakah valid? " + validScore);

        // Test nilai batas
        int[] testScores = {0, 100, -1, 101};
        for (int s : testScores) {
            boolean isValid = (s >= 0) && (s <= 100);
            System.out.println("Score = " + s + " = Apakah valid? " + isValid);
        }

        // --- Pengecekan suhu ---
        int[] temperatures = {-10, 0, 25, 40, -11, 41};
        for (int t : temperatures) {
            boolean validTemperature = (t >= -10) && (t <= 40);
            System.out.println("Suhu = " + t + "°C = Apakah dalam rentang valid? " + validTemperature);

            int height = 175;
            int minHeight = 160;
            int maxHeight = 200;

            boolean isHeightValid = (height >= minHeight) && (height <= maxHeight);
            System.out.println("Tinggi " + height + " cm = valid? " + isHeightValid);

            // --- Sistem penilaian ---
            int[] testscores = {95, 82, 76, 61, 45};
            for (int Score : testScores) {
                String Grade;
                if (score >= 90) {
                    Grade = "A";
                } else if (score >= 80) {
                    Grade = "B";
                } else if (score >= 70) {
                    Grade = "C";
                } else if (score >= 60) {
                    Grade = "D";
                } else {
                    Grade = "F";
                }
                System.out.println("Score: " + score + " = Grade: " + grade);
            }
        }
    }
}