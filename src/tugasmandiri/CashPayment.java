package tugasmandiri;
import java.util.Scanner; 
import java.text.DecimalFormat;

public class CashPayment extends Pembayaran {

    public CashPayment(double jumlah, Kamar kamar, Tamu tamu) {
        super(jumlah, kamar, tamu);
    }

    @Override
    public boolean prosesBayar() {
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#,###");
        System.out.print("Bayar tunai Rp " + df.format(jumlah) + " (y/n): ");  
        String jawab = sc.nextLine().toLowerCase();
        return jawab.equals("y");
    }

    @Override
    public void cetakStruk() {
        DecimalFormat df = new DecimalFormat("#,###"); 
        System.out.println("\n=== STRUK PEMBAYARAN TUNAI ===");
        System.out.println("Tamu   : " + tamu.nama);
        System.out.println("Kamar  : " + kamar.nomor + " (" + kamar.tipe + ")");
        System.out.println("Total  : Rp " + df.format(jumlah)); 
        System.out.println("Metode : TUNAI");
         System.out.println("\nSelamat menikmati menginap di Dokja Star Hotel!");
    }
}
