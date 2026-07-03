public class Exception1 {
    public static void main(String[] args) {
        int a[] = new int[5]; // Array memiliki indeks 0 sampai 4

        // Blok try-catch untuk menangkap error saat mengakses indeks 5
        try {
            a[5] = 100; // Ini akan memicu ArrayIndexOutOfBoundsException
        } 
        catch (Exception e) {
            System.out.println("Terjadi pelanggaran memory");
        }
    }
}