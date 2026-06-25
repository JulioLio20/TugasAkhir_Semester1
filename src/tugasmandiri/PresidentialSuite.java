package tugasmandiri;
public class PresidentialSuite extends Kamar {
    public boolean aksesLounge;
    public double layananVIP;

    public PresidentialSuite(int nomor, String namaTamu, double hargaDasar,
                             boolean aksesLounge, double layananVIP) {
        super(nomor, namaTamu, hargaDasar, "Presidential Suite");
        this.aksesLounge = aksesLounge;
        this.layananVIP = layananVIP;
    }

    @Override
    public double hitungHargaPerMalam() {
        double biayaLounge = aksesLounge ? 500000 : 0;
        return hargaDasar + biayaLounge + layananVIP;
    }
}
