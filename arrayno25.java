import java.util.Scanner;
public class arrayno25 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Jumlah mata kuliah: ");
        int jumlahMK = input.nextInt();
        input.nextLine();

        String[] namaMK = new String[jumlahMK];
        int[] bobotSKS = new int[jumlahMK];
        String[] nilaiHuruf = new String[jumlahMK];
        double[] nilaiSetara = new double[jumlahMK];

        double totalBobot = 0;
        int totalSKS = 0;

        for (int i = 0; i < jumlahMK; i++) {

            System.out.println("\nMata Kuliah ke-" + (i+1));
            System.out.print("Nama Mata Kuliah : ");
            namaMK[i] = input.nextLine();
            System.out.print("Bobot SKS        : ");
            bobotSKS[i] = input.nextInt();
            input.nextLine();
            System.out.print("Nilai Huruf      : ");
            nilaiHuruf[i] = input.nextLine().toUpperCase();
            switch (nilaiHuruf[i]) {
                case "A":
                    nilaiSetara[i] = 4.0;
                    break;
                case "B+":
                    nilaiSetara[i] = 3.5;
                    break;
                case "B":
                    nilaiSetara[i] = 3.0;
                    break;
                case "C+":
                    nilaiSetara[i] = 2.5;
                    break;
                case "C":
                    nilaiSetara[i] = 2.0;
                    break;
                case "D":
                    nilaiSetara[i] = 1.0;
                    break;
                default:
                    nilaiSetara[i] = 0.0;  }

            totalBobot += nilaiSetara[i] * bobotSKS[i];
            totalSKS += bobotSKS[i];
        }
        double IP = totalBobot / totalSKS;
        System.out.println("\n=== HASIL PERHITUNGAN IP SEMESTER ===");
        System.out.printf("%-25s %-10s %-15s %-10s\n",
                "Mata Kuliah", "SKS", "Nilai Huruf", "Nilai Mutu");
        for (int i = 0; i < jumlahMK; i++) {
            System.out.printf("%-25s %-10d %-15s %-10.2f\n",
                    namaMK[i], bobotSKS[i],
                    nilaiHuruf[i], nilaiSetara[i]);
        }

        System.out.println("\nTotal SKS : " + totalSKS);
        System.out.printf("IP Semester : %.2f\n", IP);
    }
}
