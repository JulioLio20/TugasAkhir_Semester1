package tugasmandiri;
public class SuiteRoom extends Kamar {
    public boolean aksesLounge;

    public SuiteRoom(int nomor, String namaTamu, double hargaDasar, boolean aksesLounge) {
        super(nomor, namaTamu, hargaDasar, "Suite Room");
        this.aksesLounge = aksesLounge;
    }

    @Override
    public double hitungHargaPerMalam() {
        // Suite: dapat akses lounge gratis → harga dasar + biaya lounge
        double biayaLounge = aksesLounge ? 200000 : 0;
        return hargaDasar + biayaLounge;
    }
}
