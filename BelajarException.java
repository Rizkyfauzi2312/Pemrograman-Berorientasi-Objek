import java.util.Scanner;
import java.util.InputMismatchException;

public class BelajarException {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.println("=== PROGRAM PEMBAGIAN ANGKA ===");
            
            System.out.print("Masukkan angka pertama (pembilang): ");
            int angka1 = input.nextInt(); // Memicu InputMismatchException jika diisi huruf/teks

            System.out.print("Masukkan angka kedua (penyebut): ");
            int angka2 = input.nextInt();

            int hasil = angka1 / angka2; // Memicu ArithmeticException jika angka2 bernilai 0
            System.out.println("Hasil pembagian: " + hasil);

        } 
        catch (InputMismatchException e) {
            System.out.println("\n[ERROR] Input salah! Anda harus memasukkan angka bulat.");
        } 
        catch (ArithmeticException e) {
            System.out.println("\n[ERROR] Kesalahan matematika! Angka tidak boleh dibagi dengan nol (0).");
        } 
        finally {
            System.out.println("--------------------------------------");
            System.out.println("Blok FINALLY dijalankan: Menutup scanner.");
            input.close(); 
        }

        System.out.println("Program selesai dengan aman tanpa crash!");
    }
}