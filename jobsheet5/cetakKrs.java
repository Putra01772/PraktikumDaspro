import java.util.Scanner;
public class cetakKrs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Cetak KRS SIAKAD ---");
        System.out.print("Apakah UKT sudah lunas? (true/false): ");
        boolean uktLunas = sc.nextBoolean(); // Input is read and stored in uktLunas
        
        sc.close(); 
        
        if (uktLunas) {
            System.out.println("Pembayaran UKT terverifikasi");
            System.out.println("Silakan cetak KRS dan minta tanda tangan DPA");
        }
        else 
        {System.out.println("UKT belum lunas,mohon melakukan pembayaran terlebih dahulu");

        }
    }
}
