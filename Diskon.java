import java.util.Scanner;

public class Diskon {
    public static void main(String[] args) {
        Scanner add = new Scanner(System.in);

        System.out.print("Masukkan jumlah total belanja Anda: ");
        double totalBelanja = add.nextDouble();
        if (totalBelanja < 0) {
            System.out.println("Error: Total belanja tidak bisa negatif.");
        }

        System.out.print("Masukkan tipe member Anda (platinum/gold/silver/tidak Ada): ");
        String tipeMember = add.next();

        double diskonUtama = (totalBelanja > 500000) ? 0.20 : (totalBelanja > 250000) ? 0.10 : 0.0;
        double hargaSetelahDiskon = totalBelanja - (totalBelanja * diskonUtama);
            
        double diskonTambahan = 0.0;
        switch (tipeMember) {
            case "platinum": 
                diskonTambahan = 0.05; 
                break;
            case "gold": 
                diskonTambahan = 0.03; 
                break;
            case "silver": 
                diskonTambahan = 0.02; 
                break;
            default: 
                break; 
            }

        double hargaFinal = hargaSetelahDiskon - (hargaSetelahDiskon * diskonTambahan);
        double totalDisc = diskonUtama + diskonTambahan;
        String statusDiskon = (diskonUtama > 0.0) ? "Anda mendapatkan diskon      : " + (totalDisc) : 
                              (diskonTambahan > 0.0) ? "Anda mendapatkan diskon      : " + (totalDisc) : "Anda tidak mendapatkan diskon";
            
        add.close();
            
        System.out.println("Harga setelah diskon utama   : " + hargaSetelahDiskon);
        System.out.println("Harga setelah diskon tambahan: " + hargaFinal);
        System.out.println(statusDiskon);

    }
}
