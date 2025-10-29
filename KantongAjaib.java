import java.util.Scanner;

public class KantongAjaib {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int kapasitasA = 0, kapasitasB = 0, kapasitasC = 0, maxA = 20, maxB = 35, maxC = 10; 
        String pilihan;
        while (true) {
            int berat, noKantong; // Bagian 1: Deklarasi variabel
            System.out.print("Masukkan barang ke kantong berapa? ");
            noKantong = sc.nextInt(); // Bagian 2: Membaca input nomor kantong
            System.out.print("Berapa berat barang? ");
            berat = sc.nextInt();
            sc.nextLine(); 
            switch (noKantong) { // Bagian 3: Variabel untuk switch
                case 1:
                    kapasitasA += berat; // Bagian 4: Menambah kapasitas kantong A
                    break;
                case 2:
                    kapasitasB += berat; 
                    break;
                case 3:
                    kapasitasC += berat; // Bagian 5: Menambah kapasitas kantong C
                    break;
            }
            System.out.print("Input lagi [Y/N]? ");
            pilihan = sc.nextLine();
            if (pilihan.equalsIgnoreCase("N")) { 
                break;
            }
        }
        
        // Perbaikan rumus: (kapasitas terisi / kapasitas max) * 100
        double aTerpakai = (double) kapasitasA * 100 / maxA;
        double bTerpakai = (double) kapasitasB * 100 / maxB;
        double cTerpakai = (double) kapasitasC * 100 / maxC;

        System.out.println("Total kantong A terisi " + kapasitasA + " kg. Kapasitas terisi " + aTerpakai + "%");
        System.out.println("Total kantong B terisi " + kapasitasB + " kg. Kapasitas terisi " + bTerpakai + "%");
        System.out.println("Total kantong C terisi " + kapasitasC + " kg. Kapasitas terisi " + cTerpakai + "%");
        sc.close();
    }
}