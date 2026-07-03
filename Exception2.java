public class Exception2 {
    public static void main(String[] args) {
        int i = 0;
        String greetings[] = {
            "Hello World!",
            "No, I mean it!",
            "HELLO WORLD!"
        }; // Array hanya memiliki 3 elemen (indeks 0, 1, 2)

        while (i < 4) { // Perulangan akan mencoba mengakses indeks sampai 3
            try {
                System.out.println(greetings[i]);
                i++;
            } 
            catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Resetting index value");
                i = 0; // Mengembalikan indeks ke 0 agar tidak crash dan perulangan berlanjut
                break; // Keluar dari perulangan agar tidak terjadi loop selamanya (infinite loop)
            }
        }
    }
}