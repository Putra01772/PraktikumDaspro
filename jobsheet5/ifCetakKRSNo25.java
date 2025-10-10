import java.util.Scanner;
public class ifCetakKRSNo25 {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Cetak KRS SIAKAD ---");
        System.out.print("Apakah UKT sudah lunas? (true/false): ");
        boolean uktLunas = sc.nextBoolean(); // Input is read and stored in uktLunas

        sc.close();

        // Struktur IF-ELSE asli
        if (uktLunas) {
            System.out.println("Pembayaran UKT terverifikasi");
            System.out.println("Silakan cetak KRS dan minta tanda tangan DPA");
        }
        else
        {System.out.println("UKT belum lunas,mohon melakukan pembayaran terlebih dahulu");
        }

        // --- Tambahan Baris Baru: Implementasi Ternary Operator ---
        
        // Ternary Operator untuk menghasilkan pesan status
        String pesanStatus = uktLunas ? "Pembayaran UKT terverifikasi" : "UKT belum lunas,mohon melakukan pembayaran terlebih dahulu";
        
        System.out.println("\n--- Output Menggunakan Ternary Operator ---");
        System.out.println(pesanStatus);
        
        // Menambahkan pesan lanjutan HANYA jika uktLunas TRUE
        if (uktLunas) {
             System.out.println("Silakan cetak KRS dan minta tanda tangan DPA");
        }
        
    }
}
