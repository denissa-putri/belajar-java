import java.util.Scanner;

public class DurasiKerja {
    public static void main(String[] args) {
        int durasi, jamMulai, jamAkhir; // Bagian 1: Tipe data variabel
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jam mulai kerja: ");
        jamMulai = sc.nextInt();
        System.out.print("Masukkan jam akhir kerja: ");
        jamAkhir = sc.nextInt();

        durasi = jamAkhir - jamMulai; // Bagian 2: Menghitung durasi

        if (durasi > 8) { // Bagian 3: Kondisi overtime
            System.out.println("Overtime");
        } else if (durasi >= 6) { // Bagian 4: Kondisi normal
            System.out.println("Normal");
        } else {
            System.out.println("Kurang"); // Bagian 5: Kondisi kurang
        }

        sc.close();
    }
}