import java.util.Scanner;

public class GiziBalita {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan usia balita (1-5 bulan): ");
        int usia = sc.nextInt();
        System.out.print("Masukkan berat badan (kg): ");
        double berat = sc.nextDouble();
        System.out.print("Masukkan panjang badan (cm): ");
        double panjang = sc.nextDouble();

        String statusBerat = "";
        String statusPanjang = "";

        switch (usia) {
            case 1:
                statusBerat = (berat < 2.9) ? "Under" : (berat > 6.6) ? "Over" : "Normal";
                statusPanjang = (panjang < 48.9) ? "Under" : (panjang > 60.6) ? "Over" : "Normal";
                break;
            case 2:
                statusBerat = (berat < 3.8) ? "Under" : (berat > 8.0) ? "Over" : "Normal";
                statusPanjang = (panjang < 52.4) ? "Under" : (panjang > 64.4) ? "Over" : "Normal";
                break;
            case 3:
                statusBerat = (berat < 4.4) ? "Under" : (berat > 9.0) ? "Over" : "Normal";
                statusPanjang = (panjang < 55.3) ? "Under" : (panjang > 67.6) ? "Over" : "Normal";
                break;
            case 4:
                statusBerat = (berat < 4.9) ? "Under" : (berat > 9.7) ? "Over" : "Normal";
                statusPanjang = (panjang < 57.6) ? "Under" : (panjang > 70.1) ? "Over" : "Normal";
                break;
            case 5:
                statusBerat = (berat < 5.3) ? "Under" : (berat > 10.4) ? "Over" : "Normal";
                statusPanjang = (panjang < 59.6) ? "Under" : (panjang > 72.2) ? "Over" : "Normal";
                break;
            default:
                System.out.println("Usia yang dimasukkan tidak valid (hanya 1-5 bulan).");
                sc.close();
                return;
        }
        
        if (statusBerat.equals("Under") && statusPanjang.equals("Under")) {
            System.out.println("Tingkat gizi balita adalah kurang.");
        } else if (statusBerat.equals("Over") && statusPanjang.equals("Over")) {
            System.out.println("Tingkat gizi balita berlebih.");
        } else {
            System.out.println("Tingkat gizi balita berada pada batas normal.");
        }
        
        sc.close();
    }
}