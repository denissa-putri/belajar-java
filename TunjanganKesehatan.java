import java.util.Scanner;
  public class TunjanganKesehatan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int anggota = 0 , tunjangan = 0 ;

        System.out.print("Jumlah anggota keluarga: ");
        anggota = sc.nextInt();

        if (anggota > 3 ) {
          tunjangan = 100000 * anggota;  
        }
         else if (anggota >+ 3 );
          tunjangan = 100000 * anggota; {
        }
        if (anggota < 3) {
          tunjangan = 50000 * anggota;  
        }  
        System.out.println("Besar Tunjangan Kesehatan: " + tunjangan );  
        sc.close();
        }
      }
      

