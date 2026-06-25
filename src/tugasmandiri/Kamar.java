package tugasmandiri;
public class Kamar implements Serviceable {
    public int nomor;
    public String namaTamu;
    public double hargaDasar;
    public String tipe;

    public Kamar(int nomor, String namaTamu, double hargaDasar, String tipe) {
        this.nomor = nomor;
        this.namaTamu = namaTamu;
        this.hargaDasar = hargaDasar;
        this.tipe = tipe;
    }

    public double hitungHargaPerMalam() {
        return hargaDasar;
    }

    public void infoKamar() {
        System.out.println("\n=== DATA KAMAR ===");
        System.out.println("Tipe        : " + tipe);
        System.out.println("Nomor       : " + nomor);
        System.out.println("Nama Tamu   : " + namaTamu);
        System.out.println("Harga/Malam : Rp " + hitungHargaPerMalam());
    }

    @Override
    public void requestCleaning() {
        System.out.println("[SERVICE] Cleaning dijadwalkan untuk kamar " + nomor);
    }

    @Override
    public void orderFood(String menu) {
        System.out.println("[SERVICE] Pesanan \"" + menu + "\" dikirim ke kamar " + nomor);
    }
}
