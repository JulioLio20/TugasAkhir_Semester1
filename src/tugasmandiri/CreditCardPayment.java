package tugasmandiri;
import java.util.Scanner;
import java.text.DecimalFormat;

public class CreditCardPayment extends Pembayaran {
    private String noKartu;
    private static final DecimalFormat df = new DecimalFormat("#,###"); 

    public CreditCardPayment(double jumlah, Kamar kamar, Tamu tamu, Scanner sc) {
        super(jumlah, kamar, tamu);
        System.out.print("Masukkan nomor kartu kredit: ");
        this.noKartu = sc.nextLine();
    }

    @Override
    public boolean prosesBayar() {
        System.out.println("Memproses pembayaran kartu kredit ****" + 
                          noKartu.substring(noKartu.length()-4) + "...");
        return true; // simulasi selalu berhasil
    }

    @Override
    public void cetakStruk() {
        System.out.println("\n=== STRUK PEMBAYARAN KARTU KREDIT ===");
        System.out.println("Tamu           : " + tamu.nama);
        System.out.println("Kamar          : " + kamar.nomor + " (" + kamar.tipe + ")");
        System.out.println("Lokasi         : Lantai " + (kamar.nomor / 100));
        System.out.println("Total Bayar    : Rp " + df.format(jumlah));
        System.out.println("Kartu Kredit   : ****" + noKartu.substring(noKartu.length()-4));
        System.out.println("=== TERIMA KASIH ===");
        System.out.println("\nSelamat menikmati menginap di Dokja Star Hotel!");    
    }
}
