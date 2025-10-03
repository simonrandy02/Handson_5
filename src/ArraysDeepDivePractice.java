import java.util.Arrays;
import java.util.Random;

public class ArraysDeepDivePractice {
    public static void main(String[] args) {
        /*
         * Implementasi lengkap latihan Arrays Deep Dive
         */

        // ===== ARRAY MULTIDIMENSI DASAR =====
        System.out.println("=== ARRAY MULTIDIMENSI DASAR ===");

        // Latihan 1: Membuat dan mengisi array 2D (matriks)
        int[][] matriks = new int[3][4];
        int val = 1;
        for (int i = 0; i < matriks.length; i++) {
            for (int j = 0; j < matriks[i].length; j++) {
                matriks[i][j] = val++;
            }
        }
        System.out.println("Latihan 1: Matriks 3x4:");
        displayMatrix(matriks);

        // Latihan 2: Array 2D dengan inisialisasi langsung (papan 3x3)
        String[][] papan = {
                {".", ".", "."},
                {".", ".", "."},
                {".", ".", "."}
        };
        // diagonal X
        papan[0][0] = "X";
        papan[1][1] = "X";
        papan[2][2] = "X";
        // O positions
        papan[0][2] = "O";
        papan[1][0] = "O";
        papan[2][1] = "O";
        System.out.println("\nLatihan 2: Papan 3x3:");
        for (int i = 0; i < papan.length; i++) {
            for (int j = 0; j < papan[i].length; j++) {
                System.out.print(papan[i][j] + (j < papan[i].length - 1 ? " | " : ""));
            }
            System.out.println();
            if (i < papan.length - 1) System.out.println("--+---+--");
        }

        // ===== ARRAY JAGGED (IRREGULAR) =====
        System.out.println("\n=== ARRAY JAGGED (IRREGULAR) ===");

        // Latihan 3: Array dengan panjang baris yang berbeda
        int[][] jagged = new int[4][];
        jagged[0] = new int[2];
        jagged[1] = new int[4];
        jagged[2] = new int[3];
        jagged[3] = new int[5];
        int counter = 1;
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                jagged[i][j] = counter++;
            }
        }
        System.out.println("Latihan 3: Array jagged dan panjang tiap baris:");
        for (int i = 0; i < jagged.length; i++) {
            System.out.println("Baris " + i + " (panjang " + jagged[i].length + "): " + Arrays.toString(jagged[i]));
        }

        // ===== OPERASI LANJUTAN PADA ARRAY =====
        System.out.println("\n=== OPERASI LANJUTAN PADA ARRAY ===");

        // Latihan 4: Operasi matematika pada array 2D
        int[][] m1 = {
                {1, 2, 3},
                {4, 5, 6}
        };
        int[][] m2 = {
                {6, 5, 4},
                {3, 2, 1}
        };
        System.out.println("Matriks A:");
        displayMatrix(m1);
        System.out.println("Matriks B:");
        displayMatrix(m2);

        int[][] sum = addMatrices(m1, m2);
        System.out.println("Hasil penjumlahan A + B:");
        displayMatrix(sum);

        int scalar = 2;
        int[][] scaled = multiplyByScalar(sum, scalar);
        System.out.println("Hasil dikali scalar " + scalar + ":");
        displayMatrix(scaled);

        // ===== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE =====
        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");

        int[] numbers = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Original numbers: " + Arrays.toString(numbers));

        int[] sortedNumbers = sortArray(numbers);
        System.out.println("Sorted: " + Arrays.toString(sortedNumbers));

        int[] reversed = reverseArray(numbers);
        System.out.println("Reversed original (without modifying original): " + Arrays.toString(reversed));

        int[] minmax = findMinMax(numbers);
        System.out.println("Min = " + minmax[0] + ", Max = " + minmax[1]);

        // ===== UTILITY METHODS JAVA.UTIL.ARRAYS =====
        System.out.println("\n=== UTILITY METHODS JAVA.UTIL.ARRAYS ===");

        int[] data = {5, 2, 8, 1, 9, 3};
        System.out.println("toString: " + Arrays.toString(data));

        int[] dataCopyForSort = Arrays.copyOf(data, data.length);
        Arrays.sort(dataCopyForSort);
        System.out.println("sorted data: " + Arrays.toString(dataCopyForSort));

        int key = 8;
        int pos = Arrays.binarySearch(dataCopyForSort, key);
        System.out.println("binarySearch for " + key + " -> index: " + pos);

        int notFound = 7;
        int pos2 = Arrays.binarySearch(dataCopyForSort, notFound);
        System.out.println("binarySearch for " + notFound + " -> returned: " + pos2 + " (negative -> not found)");

        int[] filled = new int[5];
        Arrays.fill(filled, 7);
        System.out.println("filled array: " + Arrays.toString(filled));

        int[] a1 = {1, 2, 3};
        int[] a2 = {1, 2, 3};
        System.out.println("Arrays.equals(a1, a2): " + Arrays.equals(a1, a2));

        int[] copied = Arrays.copyOf(a1, 5); // extended copy
        System.out.println("copyOf a1 to length 5: " + Arrays.toString(copied));

        // ===== ARRAY 3D DAN KOMPLEKS =====
        System.out.println("\n=== ARRAY 3D DAN KOMPLEKS ===");

        int[][][] arr3d = new int[2][3][4];
        int n = 1;
        for (int i = 0; i < arr3d.length; i++) {
            for (int j = 0; j < arr3d[i].length; j++) {
                for (int k = 0; k < arr3d[i][j].length; k++) {
                    arr3d[i][j][k] = n++;
                }
            }
        }
        System.out.println("3D array (2 x 3 x 4):");
        for (int i = 0; i < arr3d.length; i++) {
            System.out.println("Block " + i + ":");
            displayMatrix(arr3d[i]);
            System.out.println();
        }

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");

        // Latihan 8: Sistem nilai mahasiswa
        String[] namaMahasiswa = {"Alice", "Bob", "Charlie", "Diana", "Eva"};
        String[] mataKuliah = {"Math", "Physics", "Chemistry", "Biology"};
        int[][] grades = new int[namaMahasiswa.length][mataKuliah.length];
        fillRandomGrades(grades, 60, 100);

        System.out.println("Nilai mahasiswa:");
        // Header
        System.out.print(String.format("%-10s", "Nama"));
        for (String mk : mataKuliah) {
            System.out.print(String.format("%8s", mk));
        }
        System.out.println(String.format("%10s", "Avg"));

        double highestAvg = -1;
        int bestIdx = -1;
        // print rows & compute average per mahasiswa
        for (int i = 0; i < grades.length; i++) {
            System.out.print(String.format("%-10s", namaMahasiswa[i]));
            for (int j = 0; j < grades[i].length; j++) {
                System.out.print(String.format("%8d", grades[i][j]));
            }
            double avg = calculateAverage(grades[i]);
            System.out.println(String.format("%10.2f", avg));
            if (avg > highestAvg) {
                highestAvg = avg;
                bestIdx = i;
            }
        }

        // average per mata kuliah
        System.out.println("\nRata-rata per mata kuliah:");
        for (int j = 0; j < mataKuliah.length; j++) {
            int[] col = new int[grades.length];
            for (int i = 0; i < grades.length; i++) {
                col[i] = grades[i][j];
            }
            System.out.println(mataKuliah[j] + " -> " + String.format("%.2f", calculateAverage(col)));
        }

        System.out.println("\nMahasiswa dengan rata-rata tertinggi: " + namaMahasiswa[bestIdx] +
                " (Avg = " + String.format("%.2f", highestAvg) + ")");

        // Latihan 9: Game Tic-Tac-Toe sederhana
        System.out.println("\n=== Latihan 9: Tic-Tac-Toe sederhana ===");
        char[][] board = new char[3][3];
        // inisialisasi dengan spasi (kosong)
        for (int i = 0; i < 3; i++) Arrays.fill(board[i], ' ');

        // Simulasikan langkah
        simulateMove(board, 0, 0, 'X'); // X
        simulateMove(board, 0, 1, 'O'); // O
        simulateMove(board, 1, 1, 'X'); // X
        simulateMove(board, 0, 2, 'O'); // O
        simulateMove(board, 2, 2, 'X'); // X -> seharusnya X menang (diagonal)

        char winner = checkWinner(board);
        if (winner != ' ') {
            System.out.println("Pemenang: " + winner);
        } else if (isBoardFull(board)) {
            System.out.println("Permainan seri (draw).");
        } else {
            System.out.println("Belum ada pemenang.");
        }

        System.out.println("\n=== Semua latihan selesai ===");
    }

    // ===== IMPLEMENTASI METHODS =====

    // Method untuk penjumlahan matriks
    public static int[][] addMatrices(int[][] matrix1, int[][] matrix2) {
        if (matrix1 == null || matrix2 == null) {
            throw new IllegalArgumentException("Matriks tidak boleh null");
        }
        if (matrix1.length != matrix2.length) {
            throw new IllegalArgumentException("Jumlah baris harus sama");
        }
        int rows = matrix1.length;
        int cols = matrix1[0].length;
        // cek konsistensi kolom
        for (int i = 0; i < rows; i++) {
            if (matrix1[i].length != cols || matrix2[i].length != cols) {
                throw new IllegalArgumentException("Semua baris harus memiliki jumlah kolom yang sama");
            }
        }
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }
        return result;
    }

    // Method untuk perkalian scalar
    public static int[][] multiplyByScalar(int[][] matrix, int scalar) {
        if (matrix == null) throw new IllegalArgumentException("Matriks tidak boleh null");
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            if (matrix[i].length != cols) throw new IllegalArgumentException("Baris tidak konsisten");
            for (int j = 0; j < cols; j++) {
                result[i][j] = matrix[i][j] * scalar;
            }
        }
        return result;
    }

    // Method untuk sorting array
    public static int[] sortArray(int[] arr) {
        if (arr == null) return null;
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);
        return copy;
    }

    // Method untuk reverse array
    public static int[] reverseArray(int[] arr) {
        if (arr == null) return null;
        int[] rev = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            rev[i] = arr[arr.length - 1 - i];
        }
        return rev;
    }

    // Method untuk find min dan max
    public static int[] findMinMax(int[] arr) {
        if (arr == null || arr.length == 0) throw new IllegalArgumentException("Array kosong atau null");
        int min = arr[0];
        int max = arr[0];
        for (int v : arr) {
            if (v < min) min = v;
            if (v > max) max = v;
        }
        return new int[]{min, max};
    }

    // Method untuk display array 2D (baris x kolom)
    public static void displayMatrix(int[][] matrix) {
        if (matrix == null) {
            System.out.println("null matrix");
            return;
        }
        for (int i = 0; i < matrix.length; i++) {
            System.out.print("[");
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(String.format("%4d", matrix[i][j]));
                if (j < matrix[i].length - 1) System.out.print(", ");
            }
            System.out.println(" ]");
        }
    }

    // Overload displayMatrix untuk 2D slice from 3D
    public static void displayMatrix(int[][] matrix, boolean pad) {
        displayMatrix(matrix);
    }

    // Method untuk mengisi array 2D dengan nilai random
    public static void fillRandomGrades(int[][] grades, int min, int max) {
        if (grades == null) return;
        Random r = new Random();
        for (int i = 0; i < grades.length; i++) {
            for (int j = 0; j < grades[i].length; j++) {
                grades[i][j] = r.nextInt(max - min + 1) + min;
            }
        }
    }

    // Method untuk menghitung rata-rata array
    public static double calculateAverage(int[] values) {
        if (values == null || values.length == 0) return 0.0;
        double sum = 0;
        for (int v : values) sum += v;
        return sum / values.length;
    }

    // ===== Tambahan untuk Tic-Tac-Toe =====
    public static void simulateMove(char[][] board, int row, int col, char player) {
        if (board[row][col] == ' ') {
            board[row][col] = player;
        } else {
            System.out.println("Posisi (" + row + "," + col + ") sudah terisi.");
            return;
        }
        System.out.println("\nMove: " + player + " -> (" + row + "," + col + ")");
        displayBoard(board);
    }

    public static void displayBoard(char[][] board) {
        System.out.println("Board:");
        for (int i = 0; i < board.length; i++) {
            System.out.print(" ");
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j]);
                if (j < board[i].length - 1) System.out.print(" | ");
            }
            System.out.println();
            if (i < board.length - 1) System.out.println("---+---+---");
        }
    }

    public static char checkWinner(char[][] b) {
        // rows
        for (int i = 0; i < 3; i++) {
            if (b[i][0] != ' ' && b[i][0] == b[i][1] && b[i][1] == b[i][2]) return b[i][0];
        }
        // cols
        for (int j = 0; j < 3; j++) {
            if (b[0][j] != ' ' && b[0][j] == b[1][j] && b[1][j] == b[2][j]) return b[0][j];
        }
        // diagonals
        if (b[0][0] != ' ' && b[0][0] == b[1][1] && b[1][1] == b[2][2]) return b[0][0];
        if (b[0][2] != ' ' && b[0][2] == b[1][1] && b[1][1] == b[2][0]) return b[0][2];

        return ' '; // no winner
    }

    public static boolean isBoardFull(char[][] b) {
        for (int i = 0; i < b.length; i++) {
            for (int j = 0; j < b[i].length; j++) {
                if (b[i][j] == ' ') return false;
            }
        }
        return true;
    }
}
