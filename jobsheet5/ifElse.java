import java.util.Scanner;
public class ifElse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int angka;
        System.out.println("--- Pengecekan Bilangan Ganjil/Genap ---");
        System.out.print("Masukkan sebuah bilangan (angka): ");
        angka= sc.nextInt(); 
        if (angka % 2 == 0) { 
            System.out.println("Genap"); 
        } else { 
            System.out.println("Ganjil");
        }
        sc.close();
    }
}