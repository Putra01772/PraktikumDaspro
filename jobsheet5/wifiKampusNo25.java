import java.util.Scanner;
public class wifiKampusNo25 {
    public static void main(String[] args) {
     Scanner sc = new Scanner (System.in);
        String jenisPengguna;
        int JumlahSKS;
        System.out.print("Jenis Pengguna (mahasiswa/dosen): ");
        jenisPengguna = sc.nextLine();

        if (jenisPengguna.equalsIgnoreCase ("Dosen")){
            System.out.println("Akses Wifi diberikan (dosen)");
           }else if (jenisPengguna.equalsIgnoreCase("Mahasiswa")){
            System.out.print("Input jumlah SKS: ");
            JumlahSKS = sc.nextInt();
            if (JumlahSKS >= 12){
            System.out.println("Akses Wifi diberikan (mahasiswa aktif)");
           }else{
           System.out.println("Akses ditolak, SKS Kurang dari 12");
           }
        }else { 
        System.out.print("Akses ditolak");    
        }
}
}
