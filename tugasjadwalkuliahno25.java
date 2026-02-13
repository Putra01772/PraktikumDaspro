import java.util.Scanner;
public class tugasjadwalkuliahno25 {
    static Scanner input = new Scanner(System.in);
    static String[][] jadwal;
    static int n;
    public static void main(String[] args) {
        System.out.print("Jumlah jadwal kuliah: ");
        n = input.nextInt();
        input.nextLine();
        jadwal = new String[n][4];
        inputData();
        tampilSemua();
        cariHari();
        cariMatkul(); }

    static void inputData() {
        for (int i = 0; i < n; i++) {
            System.out.println("\nJadwal ke-" + (i+1));
            System.out.print("Nama Mata Kuliah : ");
            jadwal[i][0] = input.nextLine();
            System.out.print("Ruang            : ");
            jadwal[i][1] = input.nextLine();
            System.out.print("Hari             : ");
            jadwal[i][2] = input.nextLine();
            System.out.print("Jam              : ");
            jadwal[i][3] = input.nextLine();
        } }
    static void tampilSemua() {
        System.out.println("\n=== SELURUH JADWAL ===");
        System.out.printf("%-25s %-20s %-10s %-10s\n",
                "Mata Kuliah","Ruang","Hari","Jam");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-25s %-20s %-10s %-10s\n",
                    jadwal[i][0], jadwal[i][1],
                    jadwal[i][2], jadwal[i][3]);
        } }
    static void cariHari() {
        System.out.print("\nCari jadwal berdasarkan hari: ");
        String cari = input.nextLine();

        System.out.println("Hasil pencarian:");
        for (int i = 0; i < n; i++) {
            if (jadwal[i][2].equalsIgnoreCase(cari)) {
                System.out.println(jadwal[i][0] + " - " +
                                   jadwal[i][3] + " di " +
                                   jadwal[i][1]);
            }
    } }
    static void cariMatkul() {
        System.out.print("\nCari berdasarkan nama mata kuliah: ");
        String cari = input.nextLine();

        for (int i = 0; i < n; i++) {
            if (jadwal[i][0].equalsIgnoreCase(cari)) {
                System.out.println("Ditemukan: " +
                        jadwal[i][0] + " hari " +
                        jadwal[i][2] + " jam " +
                        jadwal[i][3]);
            }
        }
    }
}
