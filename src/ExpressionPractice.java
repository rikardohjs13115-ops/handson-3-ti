public class ExpressionPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Expression, Statement & Block
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * perbedaan antara expressions, statements, dan blocks.
         */

        // ===== EXPRESSIONS =====
        System.out.println("=== EXPRESSIONS ===");
        int a = 10;
        int b = 5;

        // Expression menjumlahkan a dan b
        int sum = a + b;

        // Expression mengalikan a dan b
        int product = a * b;

        // Boolean expression (apakah a lebih besar dari b?)
        boolean isAGreater = a > b;

        // String expression (gabungkan "Hello" dan "World")
        String greeting = "Hello" + " " + "World";

        // Method call expression (pangkat)
        double powerResult = Math.pow(2, 3); // 2^3 = 8

        // Print semua hasil
        System.out.println("a + b = " + sum);
        System.out.println("a * b = " + product);
        System.out.println("Apakah a > b? " + isAGreater);
        System.out.println("Gabungan string: " + greeting);
        System.out.println("Math.pow(2, 3) = " + powerResult);



        // ===== STATEMENTS =====
        System.out.println("\n=== STATEMENTS ===");
        // Declaration statement
        int score;
        // Assignment statement
        score = 85;
        // Conditional statement
        if (score >= 60) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
        // Loop statement
        System.out.println("Loop 1 sampai 3:");
        for (int i = 1; i <= 3; i++) {
            System.out.println("i = " + i);



            // ===== BLOCKS =====
            System.out.println("\n=== BLOCKS ===");
            int x = 15;
            // If block
            if (x > 10) {
                String category = "High";
                System.out.println("x = " + x + ", category = " + category);
            }
            // For loop block
            for (int j = 1; j <= 3; j++) {
                int iteration = j;
                System.out.println("Iterasi ke-" + iteration);
            }
            System.out.println("\n=== LATIHAN 4: VARIABLE SCOPE ===");
            int outerVariable = 100;
            {
                int innerVariable = 50;
                System.out.println("outerVariable (sebelum modifikasi) = " + outerVariable);
                System.out.println("innerVariable = " + innerVariable);
                // Modifikasi outerVariable di dalam block
                outerVariable += 25;
                System.out.println("outerVariable (setelah modifikasi) = " + outerVariable);
            }
            // outerVariable masih bisa diakses di sini
            System.out.println("outerVariable di luar block = " + outerVariable);
            // innerVariable tidak bisa diakses di luar block (akan error jika di-uncomment)
            // System.out.println(innerVariable);
        }
    }
}