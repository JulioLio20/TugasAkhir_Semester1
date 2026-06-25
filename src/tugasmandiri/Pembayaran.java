package tugasmandiri;
public abstract class Pembayaran implements Payable {
    // Atribut untuk menyimpan jumlah pembayaran
    public double jumlah;
    
    // Atribut untuk menyimpan data kamar yang dibayar
    public Kamar kamar;
    
    // Atribut untuk menyimpan data tamu yang melakukan pembayaran
    public Tamu tamu;

    public Pembayaran(double jumlah, Kamar kamar, Tamu tamu) {
        this.jumlah = jumlah;
        this.kamar = kamar;
        this.tamu = tamu;
    }
}
