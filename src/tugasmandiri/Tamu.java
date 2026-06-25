package tugasmandiri;

public class Tamu {
    public String nama;
    public int nomorKamar;
    public boolean isVIP;

    public Tamu(String nama, int nomorKamar, boolean isVIP) {
        this.nama = nama;
        this.nomorKamar = nomorKamar;
        this.isVIP = isVIP;
    }

    public void infoTamu() {
        System.out.println("=== DATA TAMU ===");
        System.out.println("Nama        : " + nama);
        System.out.println("Nomor Kamar : " + nomorKamar);
        System.out.println("Status      : " + (isVIP ? "VIP" : "Regular"));
    }
}
   

