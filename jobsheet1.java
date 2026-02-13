import java.util.Scanner;
public class jobsheet1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double tugas, kuis, uts, uas;
        System.out.print("Masukkan Nilai Tugas : ");
        tugas = input.nextDouble();
        System.out.print("Masukkan Nilai Kuis  : ");
        kuis = input.nextDouble();
        System.out.print("Masukkan Nilai UTS   : ");
        uts = input.nextDouble();
        System.out.print("Masukkan Nilai UAS   : ");
        uas = input.nextDouble();

        if (tugas < 0 || tugas > 100 ||
            kuis < 0 || kuis > 100 ||
            uts < 0 || uts > 100 ||
            uas < 0 || uas > 100) {
            System.out.println("Nilai tidak valid!");
            return;
        }

        double nilaiAkhir = (0.2 * tugas) + (0.2 * kuis) + 
                            (0.3 * uts) + (0.3 * uas);

        char nilaiHuruf;
        String keterangan;

        if (nilaiAkhir >= 80) {
            nilaiHuruf = 'A';
            keterangan = "LULUS";
        } else if (nilaiAkhir >= 75) {
            nilaiHuruf = 'B';
            keterangan = "LULUS";
        } else if (nilaiAkhir >= 65) {
            nilaiHuruf = 'C';
            keterangan = "LULUS";
        } else if (nilaiAkhir >= 50) {
            nilaiHuruf = 'D';
            keterangan = "TIDAK LULUS";
        } else {
            nilaiHuruf = 'E';
            keterangan = "TIDAK LULUS";
        }
        System.out.println("Nilai Akhir : " + nilaiAkhir);
        System.out.println("Nilai Huruf : " + nilaiHuruf);
        System.out.println("Keterangan  : " + keterangan);
    }
}
