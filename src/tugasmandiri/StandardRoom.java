package tugasmandiri;
public class StandardRoom extends Kamar {

    public StandardRoom(int nomor, String namaTamu, double hargaDasar) {
        super(nomor, namaTamu, hargaDasar, "Standard Room");
    }

    @Override
    public double hitungHargaPerMalam() {
        // Standard: hanya harga dasar, tidak ada lounge
        return hargaDasar;
    }
}
