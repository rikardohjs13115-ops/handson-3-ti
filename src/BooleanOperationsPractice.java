public class BooleanOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Boolean
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * operator boolean, operasi logika, dan evaluasi short-circuit.
         */

        // ===== OPERATOR BOOLEAN DASAR =====
        System.out.println("\n=== OPERATOR BOOLEAN DASAR ===");

        // Latihan 1: Berlatih operator AND (&&)
        // - Buat variabel boolean: isLoggedIn = true, hasPermission = false
        boolean isLoggedIn = true;
        boolean hasPermission = false;
        // - Gunakan operator AND untuk mengecek apakah user bisa akses admin panel (kedua kondisi harus true)
        if (isLoggedIn && hasPermission){
            System.out.println("user bisa akses admin panel");
        } else {
            System.out.println("akses sitolak");
        }
        // - Test keempat kombinasi operator AND:
        // true && true, true && false, false && true, false && false
        System.out.println("True & True : " + (true && true));
        System.out.println("True & False : " + (true && false));
        System.out.println("False & True : " + (false && true));
        System.out.println("False & False : " + (false && false));

        // Latihan 2: Berlatih operator OR (||)
        // - Buat variabel boolean: isWeekend = false, isHoliday = true
        boolean isWeekend = false;
        boolean isHoliday = true;
        // - Gunakan operator OR untuk mengecek apakah hari libur (salah satu kondisi bisa true)
        if (isWeekend || isHoliday){
            System.out.println("Hari ini libur");
        } else {
            System.out.println("Hari ini kerja");
        }
        // - Test keempat kombinasi operator OR:
        // true || true, true || false, false || true, false || false
        System.out.println("True || True : " + (true || true));
        System.out.println("True|| False : " + (true || false));
        System.out.println("False || True : " + (false || true));
        System.out.println("False || False : " + (false || false));

        // Buat variabel boolean
        boolean isRaining = true;
        System.out.println("isRaining = " + isRaining);

        // Gunakan NOT untuk membuat isSunny
        boolean isSunny = !isRaining;
        // Karena isRaining = true, maka !isRaining = false
        System.out.println("isSunny = !isRaining → " + isSunny);

        // Terapkan NOT dua kali
        boolean doubleNot = !(!isRaining);
        // !isRaining = false → !(false) = true (kembali ke nilai awal)
        System.out.println("!(!isRaining) → " + doubleNot);

        // Gunakan NOT dengan perbandingan
        boolean expr = !(5 > 3);
        // 5 > 3 = true, lalu !(true) = false
        System.out.println("!(5 > 3) → " + expr);




        // ===== EKSPRESI BOOLEAN GABUNGAN =====
        System.out.println("\n=== EKSPRESI BOOLEAN GABUNGAN ===");

        // Variabel kondisi siswa
        boolean attendanceGood = true;
        boolean gradesHigh = false;
        boolean behaviorGood = true;

        System.out.println("attendanceGood = " + attendanceGood);
        System.out.println("gradesHigh = " + gradesHigh);
        System.out.println("behaviorGood = " + behaviorGood);

        // 1) Siswa outstanding: semua harus true
        boolean outstanding = attendanceGood && gradesHigh && behaviorGood;
        System.out.println("\nSiswa outstanding = attendanceGood && gradesHigh && behaviorGood → " + outstanding);

        // 2) Siswa memuaskan: hadir baik + (nilai tinggi ATAU perilaku baik)
        boolean satisfactory = attendanceGood && (gradesHigh || behaviorGood);
        System.out.println("Siswa memuaskan = attendanceGood && (gradesHigh || behaviorGood) → " + satisfactory);

        // 3) Siswa perlu perbaikan: hadir buruk ATAU perilaku buruk
        boolean needsImprovement = !attendanceGood || !behaviorGood;
        System.out.println("Siswa perlu perbaikan = !attendanceGood || !behaviorGood → " + needsImprovement);
        // ===== APLIKASI PRAKTIS =====
        System.out.println("\\n=== APLIKASI PRAKTIS ===");

        // Variabel sistem keamanan
        boolean hasKeyCard = true;
        boolean knowsPassword = false;
        boolean isAuthorizedTime = true;
        boolean isEmergency = false;

        // Akses normal: semua syarat harus terpenuhi
        boolean normalAccess = hasKeyCard && knowsPassword && isAuthorizedTime;
        System.out.println("Akses normal = hasKeyCard && knowsPassword && isAuthorizedTime → " + normalAccess);

        // Akses darurat: jika darurat ATAU (punya kartu dan waktu sah)
        boolean emergencyAccess = isEmergency || (hasKeyCard && isAuthorizedTime);
        System.out.println("Akses darurat = isEmergency || (hasKeyCard && isAuthorizedTime) → " + emergencyAccess);

        // Akses ditolak: kebalikan dari (akses normal OR akses darurat)
        boolean deniedAccess = !(normalAccess || emergencyAccess);
        System.out.println("Akses ditolak = !(normalAccess || emergencyAccess) → " + deniedAccess);


        System.out.println("\n=== LATIHAN 6: PENGAMBILAN KEPUTUSAN BERDASARKAN CUACA ===");

        // Variabel kondisi cuaca
        boolean israining = false;
        boolean isSnowing = true;
        int temperature = -5;
        boolean isCloudy = true;

        // Cuaca bagus: tidak hujan, tidak salju, suhu > 0
        boolean goodWeather = !israining && !isSnowing && temperature > 0;
        System.out.println("Cuaca bagus untuk outdoor = !isRaining && !isSnowing && temperature > 0 → " + goodWeather);

        // Butuh payung: hujan ATAU (mendung dan suhu > 20)
        boolean needUmbrella = israining || (isCloudy && temperature > 20);
        System.out.println("Butuh payung = isRaining || (isCloudy && temperature > 20) → " + needUmbrella);

        // Jalan berbahaya: ada salju ATAU (hujan dan suhu < 5)
        boolean dangerousRoad = isSnowing || (israining && temperature < 5);
        System.out.println("Jalan berbahaya = isSnowing || (isRaining && temperature < 5) → " + dangerousRoad);




        // ===== EVALUASI SHORT-CIRCUIT =====
        System.out.println("\\n=== EVALUASI SHORT-CIRCUIT ===");

        int a = 5, b = 0;
        System.out.println("a = " + a + ", b = " + b);

        // Ekspresi dengan AND (&&)
        boolean result1 = (b != 0) && (a / b > 2);
        // Penjelasan:
        // - (b != 0) = false (karena b = 0)
        // - Dengan short-circuit, Java langsung tahu hasilnya pasti false,
        //   jadi bagian kanan (a / b > 2) TIDAK dievaluasi.
        // - Hasil akhir: false
        System.out.println("(b != 0) && (a / b > 2) = " + result1);

        // Ekspresi dengan OR (||)
        boolean result2 = (b == 0) || (a / b > 2);
        // Penjelasan:
        // - (b == 0) = true (karena b = 0)
        // - Dengan short-circuit, Java langsung tahu hasilnya pasti true,
        //   jadi bagian kanan (a / b > 2) TIDAK dievaluasi.
        // - Hasil akhir: true
        System.out.println("(b == 0) || (a / b > 2) = " + result2);


        boolean expensiveCheck1 = false;
        boolean expensiveCheck2 = true;

        // -------------------------
        // Simulasi AND short-circuit
        // -------------------------
        boolean resultAnd = expensiveCheck1 && expensiveCheck2;
        // Penjelasan:
        // - Langkah 1: cek expensiveCheck1 = false
        // - Karena AND (&&) butuh keduanya true, Java langsung berhenti (short-circuit).
        // - Bagian kanan (expensiveCheck2) TIDAK dievaluasi (seperti "method" tidak dipanggil).
        System.out.println("expensiveCheck1 && expensiveCheck2 = " + resultAnd);

        // -------------------------
        // Simulasi OR short-circuit
        // -------------------------
        boolean resultOr = expensiveCheck2 || expensiveCheck1;
        // Penjelasan:
        // - Langkah 1: cek expensiveCheck2 = true
        // - Karena OR (||) butuh salah satu true, Java langsung berhenti (short-circuit).
        // - Bagian kanan (expensiveCheck1) TIDAK dievaluasi (seperti "method" tidak dipanggil).
        System.out.println("expensiveCheck2 || expensiveCheck1 = " + resultOr);
    }
}