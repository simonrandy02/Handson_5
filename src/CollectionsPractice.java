import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Random;
import java.util.Arrays;

public class CollectionsPractice {
    public static void main(String[] args) {
        /*
         * Implementasi lengkap latihan Collections (1 - 14)
         */

        // ===== PERBEDAAN ARRAY VS ARRAYLIST =====
        System.out.println("=== PERBEDAAN ARRAY VS ARRAYLIST ===");

        // Latihan 1
        int[] fixedArray = new int[3]; // ukuran tetap
        fixedArray[0] = 10;
        fixedArray[1] = 20;
        fixedArray[2] = 30;

        ArrayList<Integer> dynamicList = new ArrayList<>(); // dinamis
        dynamicList.add(10);
        dynamicList.add(20);
        dynamicList.add(30);
        dynamicList.add(40);
        dynamicList.add(50);

        System.out.println("fixedArray length: " + fixedArray.length + " -> " + Arrays.toString(fixedArray));
        System.out.println("dynamicList size: " + dynamicList.size() + " -> " + dynamicList);
        // Catatan: array berukuran tetap, ArrayList bisa bertambah/berkurang.

        // ===== GENERICS DASAR =====
        System.out.println("\n=== GENERICS DASAR ===");

        ArrayList rawList = new ArrayList(); // raw type (tidak type-safe)
        rawList.add("String");
        rawList.add(123);
        rawList.add(45.6);
        System.out.println("Raw list: " + rawList);

        ArrayList<String> stringList = new ArrayList<>();
        stringList.add("Halo");
        stringList.add("Dunia");
        System.out.println("String list: " + stringList);

        ArrayList<Double> doubleList = new ArrayList<>();
        doubleList.add(3.14);
        doubleList.add(2.718);
        System.out.println("Double list: " + doubleList);

        // stringList.add(10); // contoh: ini akan error compile-time (type safety)

        // ===== OPERASI CRUD PADA ARRAYLIST =====
        System.out.println("\n=== OPERASI CRUD PADA ARRAYLIST ===");

        // Latihan 3: Create
        ArrayList<String> daftarMahasiswa = new ArrayList<>();
        daftarMahasiswa.add("Andi");
        daftarMahasiswa.add("Budi");
        daftarMahasiswa.add("Citra");
        daftarMahasiswa.add("Dewi");
        daftarMahasiswa.add("Eko");
        daftarMahasiswa.add(2, "Farah"); // sisip di index 2

        System.out.println("Daftar mahasiswa: " + daftarMahasiswa);

        // Latihan 4: Read
        String first = daftarMahasiswa.get(0);
        String last = daftarMahasiswa.get(daftarMahasiswa.size() - 1);
        boolean hasCitra = daftarMahasiswa.contains("Citra");
        int idxDewi = daftarMahasiswa.indexOf("Dewi");
        int size = daftarMahasiswa.size();
        System.out.println("First: " + first + ", Last: " + last + ", contains Citra: " + hasCitra
                + ", indexOf Dewi: " + idxDewi + ", size: " + size);

        // Latihan 5: Update
        daftarMahasiswa.set(1, "Budi Santoso");
        System.out.println("Setelah update: " + daftarMahasiswa);

        // Latihan 6: Delete
        daftarMahasiswa.remove(3); // remove by index
        daftarMahasiswa.remove("Eko"); // remove by object
        System.out.println("Setelah remove: " + daftarMahasiswa);

        daftarMahasiswa.clear();
        System.out.println("Setelah clear, isEmpty(): " + daftarMahasiswa.isEmpty());

        // ===== ITERASI ARRAYLIST =====
        System.out.println("\n=== ITERASI ARRAYLIST ===");

        // Latihan 7
        ArrayList<Integer> angka = new ArrayList<>();
        Collections.addAll(angka, 10, 20, 30, 40, 50);

        // traditional for
        System.out.print("traditional for: ");
        for (int i = 0; i < angka.size(); i++) {
            System.out.print(angka.get(i) + (i < angka.size() - 1 ? ", " : ""));
        }
        System.out.println();

        // enhanced for
        System.out.print("enhanced for: ");
        for (Integer a : angka) {
            System.out.print(a + (a.equals(50) ? "" : ", "));
        }
        System.out.println();

        // while loop
        System.out.print("while loop: ");
        int pos = 0;
        while (pos < angka.size()) {
            System.out.print(angka.get(pos) + (pos < angka.size() - 1 ? ", " : ""));
            pos++;
        }
        System.out.println();

        // iterator
        System.out.print("iterator: ");
        Iterator<Integer> it = angka.iterator();
        while (it.hasNext()) {
            Integer v = it.next();
            System.out.print(v + (v == 50 ? "" : ", "));
        }
        System.out.println();

        // ===== ARRAYLIST DENGAN TIPE DATA KOMPLEKS =====
        System.out.println("\n=== ARRAYLIST DENGAN TIPE DATA KOMPLEKS ===");

        // Latihan 8
        ArrayList<String[]> dataMahasiswa = new ArrayList<>();
        dataMahasiswa.add(new String[] {"Andi", "101", "Informatika"});
        dataMahasiswa.add(new String[] {"Budi", "102", "Sistem Informasi"});
        dataMahasiswa.add(new String[] {"Citra", "103", "Teknik Elektro"});

        System.out.println(String.format("%-12s %-8s %-20s", "Nama", "NIM", "Jurusan"));
        for (String[] r : dataMahasiswa) {
            System.out.println(String.format("%-12s %-8s %-20s", r[0], r[1], r[2]));
        }

        // ===== UTILITY METHODS COLLECTIONS =====
        System.out.println("\n=== UTILITY METHODS COLLECTIONS ===");

        // Latihan 9
        ArrayList<Integer> numbers = new ArrayList<>();
        Collections.addAll(numbers, 64, 34, 25, 12, 22, 11, 90);
        System.out.println("Original: " + numbers);

        Collections.sort(numbers);
        System.out.println("Sorted: " + numbers);

        Collections.reverse(numbers);
        System.out.println("Reversed: " + numbers);

        Collections.shuffle(numbers, new Random(42)); // seed agar reproducible
        System.out.println("Shuffled: " + numbers);

        int max = Collections.max(numbers);
        int min = Collections.min(numbers);
        System.out.println("Max: " + max + ", Min: " + min);

        int freq = Collections.frequency(numbers, 22);
        System.out.println("Frequency of 22: " + freq);

        // ===== SEARCHING DAN SORTING =====
        System.out.println("\n=== SEARCHING DAN SORTING ===");

        // Latihan 10
        ArrayList<String> buah = new ArrayList<>();
        Collections.addAll(buah, "Apel", "Jeruk", "Mangga", "Pisang", "Anggur");
        System.out.println("Buah original: " + buah);

        Collections.sort(buah);
        System.out.println("Sorted alphabetically: " + buah);

        // binary search (list harus sudah di-sort)
        String target = "Mangga";
        int foundIndex = Collections.binarySearch(buah, target);
        System.out.println("Binary search '" + target + "' -> index: " + foundIndex);

        // linear search pada list tidak terurut
        ArrayList<String> buahUnsorted = new ArrayList<>();
        Collections.addAll(buahUnsorted, "Pisang", "Mangga", "Apel", "Anggur", "Jeruk");
        String t2 = "Apel";
        int linIdx = linearSearch(buahUnsorted, t2);
        System.out.println("Linear search (unsorted) '" + t2 + "' -> index: " + linIdx);

        // ===== ARRAYLIST 2D =====
        System.out.println("\n=== ARRAYLIST 2D ===");

        // Latihan 11
        ArrayList<ArrayList<Integer>> matrix2D = new ArrayList<>();
        matrix2D.add(new ArrayList<>()); // row 0
        matrix2D.add(new ArrayList<>()); // row 1
        matrix2D.add(new ArrayList<>()); // row 2

        Collections.addAll(matrix2D.get(0), 1, 2);
        Collections.addAll(matrix2D.get(1), 3, 4, 5);
        Collections.addAll(matrix2D.get(2), 6, 7, 8, 9);

        printArrayList(matrix2D, "Matrix 2D (jagged):");
        printMatrix2D(matrix2D);

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");

        // Latihan 12: Sistem manajemen perpustakaan sederhana
        ArrayList<String[]> daftarBuku = new ArrayList<>();
        daftarBuku.add(new String[] {"Belajar Java", "Agus", "2018", "tersedia"});
        daftarBuku.add(new String[] {"Data Structures", "Budi", "2020", "tersedia"});
        daftarBuku.add(new String[] {"Algoritma", "Citra", "2016", "dipinjam"});
        daftarBuku.add(new String[] {"Basis Data", "Dewi", "2019", "tersedia"});
        daftarBuku.add(new String[] {"Jaringan Komputer", "Eko", "2017", "tersedia"});

        System.out.println("\nDaftar semua buku:");
        printDaftarBuku(daftarBuku);

        System.out.println("\nMeminjam 'Belajar Java': " + (pinjamBuku(daftarBuku, "Belajar Java") ? "Berhasil" : "Gagal"));
        System.out.println("Meminjam 'Algoritma': " + (pinjamBuku(daftarBuku, "Algoritma") ? "Berhasil" : "Gagal"));
        System.out.println("Mengembalikan 'Algoritma': " + (kembalikanBuku(daftarBuku, "Algoritma") ? "Berhasil" : "Gagal"));

        String cari = "Basis Data";
        String[] hasilCari = cariBuku(daftarBuku, cari);
        System.out.println("Cari '" + cari + "': " + (hasilCari != null ? "Ditemukan" : "Tidak ditemukan"));

        System.out.println("\nBuku tersedia:");
        printAvailableBooks(daftarBuku);

        // Latihan 13: Sistem nilai mahasiswa dinamis
        System.out.println("\n=== Latihan 13: Sistem nilai mahasiswa dinamis ===");
        ArrayList<String> students = new ArrayList<>();
        ArrayList<ArrayList<Integer>> studentGrades = new ArrayList<>();

        addStudentWithGrades(students, studentGrades, "Alya", new int[] {80, 85, 90});
        addStudentWithGrades(students, studentGrades, "Bayu", new int[] {70, 75, 78});
        addStudentWithGrades(students, studentGrades, "Cici", new int[] {88, 92, 84});

        System.out.println(String.format("%-10s %-20s %-6s", "Nama", "Nilai", "Avg"));
        for (int i = 0; i < students.size(); i++) {
            System.out.println(String.format("%-10s %-20s %-6.2f",
                    students.get(i),
                    studentGrades.get(i).toString(),
                    hitungRataRata(studentGrades.get(i))));
        }

        // ===== PERFORMANCE COMPARISON =====
        System.out.println("\n=== Latihan 14: PERFORMANCE COMPARISON ===");
        performanceComparison();

        System.out.println("\n=== Semua latihan Collections selesai ===");
    }

    // ===== HELPER METHODS =====

    public static void printArrayList(ArrayList<?> list, String title) {
        System.out.println(title);
        System.out.println(list);
    }

    public static int linearSearch(ArrayList<String> list, String target) {
        if (list == null) return -1;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(target)) return i;
        }
        return -1;
    }

    public static void printMatrix2D(ArrayList<ArrayList<Integer>> matrix) {
        for (int i = 0; i < matrix.size(); i++) {
            System.out.println("Row " + i + ": " + matrix.get(i));
        }
    }

    public static boolean pinjamBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul)) {
                if (buku[3].equalsIgnoreCase("tersedia")) {
                    buku[3] = "dipinjam";
                    return true;
                } else {
                    return false; // sudah dipinjam
                }
            }
        }
        return false; // tidak ditemukan
    }

    public static boolean kembalikanBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul)) {
                if (buku[3].equalsIgnoreCase("dipinjam")) {
                    buku[3] = "tersedia";
                    return true;
                } else {
                    return false; // sudah tersedia
                }
            }
        }
        return false;
    }

    public static String[] cariBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul)) {
                return buku;
            }
        }
        return null;
    }

    public static double hitungRataRata(ArrayList<Integer> values) {
        if (values == null || values.size() == 0) return 0.0;
        double sum = 0;
        for (int v : values) sum += v;
        return sum / values.size();
    }

    public static void printDaftarBuku(ArrayList<String[]> daftarBuku) {
        System.out.println(String.format("%-25s %-15s %-6s %-10s", "Judul", "Pengarang", "Tahun", "Status"));
        for (String[] b : daftarBuku) {
            System.out.println(String.format("%-25s %-15s %-6s %-10s", b[0], b[1], b[2], b[3]));
        }
    }

    public static void printAvailableBooks(ArrayList<String[]> daftarBuku) {
        System.out.println(String.format("%-25s %-15s %-6s", "Judul", "Pengarang", "Tahun"));
        for (String[] b : daftarBuku) {
            if (b[3].equalsIgnoreCase("tersedia")) {
                System.out.println(String.format("%-25s %-15s %-6s", b[0], b[1], b[2]));
            }
        }
    }

    public static void addStudentWithGrades(ArrayList<String> students, ArrayList<ArrayList<Integer>> studentGrades, String name, int[] grades) {
        students.add(name);
        ArrayList<Integer> g = new ArrayList<>();
        for (int x : grades) g.add(x);
        studentGrades.add(g);
    }

    public static void performanceComparison() {
        final int N = 200_000; // cukup besar untuk perbandingan kasar
        int[] arr = new int[N];
        ArrayList<Integer> list = new ArrayList<>(N);
        Random rnd = new Random(123);

        for (int i = 0; i < N; i++) {
            int v = rnd.nextInt();
            arr[i] = v;
            list.add(v);
        }

        long start = System.nanoTime();
        long sumArr = 0;
        for (int i = 0; i < N; i++) sumArr += arr[i];
        long tArrAccess = System.nanoTime() - start;

        start = System.nanoTime();
        long sumList = 0;
        for (int i = 0; i < N; i++) sumList += list.get(i);
        long tListAccess = System.nanoTime() - start;

        System.out.println("Random access sum -> array ns: " + tArrAccess + ", ArrayList ns: " + tListAccess);

        // Insert-at-begin comparison (sederhana)
        ArrayList<Integer> listForInsert = new ArrayList<>();
        for (int i = 0; i < 10000; i++) listForInsert.add(i);

        start = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            listForInsert.add(0, i);
            listForInsert.remove(0);
        }
        long tListInsert = System.nanoTime() - start;

        start = System.nanoTime();
        // Simulasi insert di array memerlukan shifting (di-simulasikan)
        int[] small = new int[10000];
        for (int i = 0; i < 1000; i++) {
            System.arraycopy(small, 0, small, 1, small.length - 1); // dummy shift
        }
        long tArrayInsertSim = System.nanoTime() - start;

        System.out.println("Insert-at-begin simulated array ns: " + tArrayInsertSim + ", ArrayList ns: " + tListInsert);

        // Linear search
        int key = arr[N / 2];
        start = System.nanoTime();
        boolean foundArr = false;
        for (int i = 0; i < N; i++) {
            if (arr[i] == key) { foundArr = true; break; }
        }
        long tArrSearch = System.nanoTime() - start;

        start = System.nanoTime();
        boolean foundList = false;
        for (int i = 0; i < N; i++) {
            if (list.get(i) == key) { foundList = true; break; }
        }
        long tListSearch = System.nanoTime() - start;

        System.out.println("Linear search -> array ns: " + tArrSearch + " (found=" + foundArr + "), ArrayList ns: " + tListSearch + " (found=" + foundList + ")");

        // Catatan: hasil bergantung pada mesin; ini perbandingan kasar.
    }
}
