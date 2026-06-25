package tugasmandiri;

import java.util.*;

public class KamarManager {
    private List<Integer> kamarTersediaStandard = new ArrayList<>(); // Lantai 1-2 (101-151, 201-251)
    private List<Integer> kamarTersediaSuite = new ArrayList<>();    // Lantai 3-5 (301-351, 401-451, 501-551)
    private List<Integer> kamarTersediaPresidential = new ArrayList<>(); // Lantai 6-7 (601-651, 701-751)
    
    public KamarManager() {
        // Inisialisasi kamar tersedia
        initKamarStandard();
        initKamarSuite();
        initKamarPresidential();
    }
    
    private void initKamarStandard() {
        for (int lantai : new int[]{1, 2}) {
            for (int nomor = 1; nomor <= 51; nomor++) {
                kamarTersediaStandard.add(lantai * 100 + nomor);
            }
        }
    }
    
    private void initKamarSuite() {
        for (int lantai : new int[]{3, 4, 5}) {
            for (int nomor = 1; nomor <= 51; nomor++) {
                kamarTersediaSuite.add(lantai * 100 + nomor);
            }
        }
    }
    
    private void initKamarPresidential() {
        for (int lantai : new int[]{6, 7}) {
            for (int nomor = 1; nomor <= 51; nomor++) {
                kamarTersediaPresidential.add(lantai * 100 + nomor);
            }
        }
    }
    
    public int alokasiKamar(int tipeKamar) {
        switch (tipeKamar) {
            case 1: // Standard
                if (!kamarTersediaStandard.isEmpty()) {
                    int kamar = kamarTersediaStandard.remove(0);
                    System.out.println("✓ Kamar Standard otomatis dialokasikan: " + kamar);
                    return kamar;
                }
                break;
            case 2: // Suite
                if (!kamarTersediaSuite.isEmpty()) {
                    int kamar = kamarTersediaSuite.remove(0);
                    System.out.println("✓ Kamar Suite otomatis dialokasikan: " + kamar);
                    return kamar;
                }
                break;
            case 3: // Presidential
                if (!kamarTersediaPresidential.isEmpty()) {
                    int kamar = kamarTersediaPresidential.remove(0);
                    System.out.println("✓ Kamar Presidential otomatis dialokasikan: " + kamar);
                    return kamar;
                }
                break;
        }
        return -1; // Kamar habis
    }
    
    public String getLantaiInfo(int nomorKamar) {
        int lantai = nomorKamar / 100;
        return "Lantai " + lantai;
    }
}
