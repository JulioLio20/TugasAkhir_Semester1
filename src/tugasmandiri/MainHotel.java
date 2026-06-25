package tugasmandiri;
import java.util.Scanner;
import java.text.DecimalFormat;

public class MainHotel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#,###");
        
        KamarManager manager = new KamarManager();
        
        System.out.println("=== WELCOME TO THE DOKJA STAR HOTEL ===");
     
        // 1. Input Tamu
        System.out.print("\nNama tamu           : ");
        String nama = sc.nextLine();
        
        // ✅ VALIDASI VIP HANYA y/n - DITAMBAH ATTEMPTS LIMIT
        System.out.print("Apakah VIP? (y/n)   : ");
        String jawabVIP;
        boolean vip = false;
        int attempts = 0;  // ← TAMBAHAN: COUNTER ATTEMPTS
        do {
            jawabVIP = sc.nextLine().toLowerCase().trim();  // ← TAMBAHAN: .trim()
            attempts++;
            if (jawabVIP.equals("y")) {
                vip = true;
                System.out.println("✓ Status VIP dikonfirmasi");
                break;
            } else if (jawabVIP.equals("n")) {
                vip = false;
                System.out.println("○ Status Regular");
                break;
            } else if (attempts >= 3) {  
                System.out.println("⏰ 3x salah, default Regular");
                vip = false;
                break;
            } else {
                System.out.print("❌ Hanya 'y' atau 'n'! Coba lagi: ");
            }
        } while (true);
        
        // TAMBAHAN: Input jumlah orang
        System.out.print("Jumlah orang dewasa : ");
        int dewasa = sc.nextInt();
        System.out.print("Jumlah anak         : ");
        int anak = sc.nextInt();
        sc.nextLine();
        System.out.print("Berapa malam menginap: ");
        int jumlahMalam = sc.nextInt();
        sc.nextLine();
        
        int totalOrang = dewasa + anak;
        
        // 2. Pilih tipe kamar dengan VALIDASI KAPASITAS
        System.out.println("\nKapasitas kamar:");
        System.out.println("1. Standard: Max 2 dewasa + 1 anak");
        System.out.println("2. Suite:    Max 3 dewasa + 1 anak");
        System.out.println("3. Presidential: Max 9 orang");
        System.out.println("Total tamu Anda: " + dewasa + " dewasa + " + anak + " anak = " + totalOrang + " orang\n");
        
        System.out.println("Pilih tipe kamar (akan dialokasikan otomatis):");
        System.out.println("1. Standard Room (Rp 500.000)");
        System.out.println("2. Suite Room    (Rp 1.000.000 + lounge)");
        System.out.println("3. Presidential  (Rp 3.000.000 + lounge + VIP)");
        System.out.print("Pilih (1-3): ");
        int pilih = sc.nextInt();
        sc.nextLine();

        // VALIDASI KAPASITAS
        boolean validKapasitas = false;
        String pesanKapasitas = "";
        switch(pilih) {
            case 1: // Standard: max 2 dewasa + 1 anak
                validKapasitas = (dewasa <= 2 && anak <= 1);
                pesanKapasitas = "Standard Room (Max: 2 dewasa + 1 anak)";
                break;
            case 2: // Suite: max 3 dewasa + 1 anak
                validKapasitas = (dewasa <= 3 && anak <= 1);
                pesanKapasitas = "Suite Room (Max: 3 dewasa + 1 anak)";
                break;
            case 3: // Presidential: max 9 orang total
                validKapasitas = (totalOrang <= 9);
                pesanKapasitas = "Presidential Suite (Max: 9 orang)";
                break;
        }
        
        if (!validKapasitas) {
            System.out.println("\n❌ Kapasitas tidak mencukupi!");
            System.out.println("Kamar " + pesanKapasitas);
            System.out.println("Tamu Anda (" + totalOrang + " orang) melebihi batas!");
            System.out.println("⚠️  Denda Rp 500.000/orang berlaku saat checkout!");
        }

        // 3. ALOKASI KAMAR OTOMATIS
        int noKamar = manager.alokasiKamar(pilih);
        if (noKamar == -1) {
            System.out.println("❌ Maaf, kamar tipe tersebut sudah penuh!");
            sc.close();
            return;
        }

        // TAMBAHAN: Extra Bed? (SUDAH 100.000)
        boolean extraBed = false;
        double biayaExtraBed = 0;
        System.out.print("\nMau extra bed? (+1 dewasa, Rp 100.000/malam) (y/n): ");
        if (sc.nextLine().toLowerCase().equals("y")) {
            extraBed = true;
            biayaExtraBed = 100000;  // ✅ 100.000
            System.out.println("✓ Extra bed ditambahkan (Rp 100.000/malam)");
        }

        // Buat objek Tamu & Kamar
        Tamu tamuVIP = new Tamu(nama, noKamar, vip);
        Kamar kamar = null;
        
        // ✅ TAMBAHAN VALIDASI DEFAULT
        switch (pilih) {
            case 1:
                kamar = new StandardRoom(noKamar, tamuVIP.nama, 500000);
                break;
            case 2:
                kamar = new SuiteRoom(noKamar, tamuVIP.nama, 1000000, true);
                break;
            case 3:
                kamar = new PresidentialSuite(noKamar, tamuVIP.nama, 3000000, true, 750000);
                break;
            default:  // ← TAMBAHAN INI
                System.out.println("❌ Pilihan salah! Hanya 1-3");
                sc.close();
                return;
        }

        // 4. Tampilkan info lengkap
        tamuVIP.infoTamu();
        System.out.println("Jumlah malam       : " + jumlahMalam + " malam");
        System.out.println("Total tamu         : " + dewasa + " dewasa + " + anak + " anak");
        System.out.println("Extra bed          : " + (extraBed ? "Ya (Rp " + df.format(biayaExtraBed) + "/malam)" : "Tidak"));
        System.out.println("Lokasi             : " + manager.getLantaiInfo(noKamar));
        kamar.infoKamar();

        // 5. Layanan Serviceable
        System.out.println("\n=== PILIH LAYANAN TAMBAHAN ===");
        System.out.println("1. Tidak ada layanan tambahan");
        System.out.println("2. Request Cleaning");
        System.out.println("3. Order Food");
        System.out.print("Pilih layanan (1-3): ");
        int layanan = sc.nextInt();
        sc.nextLine();
        
        switch(layanan) {
            case 2 -> kamar.requestCleaning();
            case 3 -> {
                System.out.print("Masukkan menu makanan: ");
                String menu = sc.nextLine();
                kamar.orderFood(menu);
            }
            default -> System.out.println("[INFO] Tidak ada layanan tambahan.");
        }

        // 6. Hitung total bayar (TAMBAH EXTRA BED)
        double hargaMalam = kamar.hitungHargaPerMalam();
        double totalHargaKamar = (hargaMalam + biayaExtraBed) * jumlahMalam;
        double pajak = totalHargaKamar * 0.10;
        double diskon = vip ? totalHargaKamar * 0.15 : 0;
        double totalBayar = totalHargaKamar + pajak - diskon;

        // TAMBAHAN: Denda jika melebihi kapasitas
        double denda = validKapasitas ? 0 : Math.max(0, totalOrang - 3) * 500000;
        if (denda > 0) {
            totalBayar += denda;
        }

        System.out.println("\n=== RINCIAN BIAYA ===");
        System.out.println("Harga kamar/malam  : Rp " + df.format(hargaMalam));
        if (extraBed) {
            System.out.println("Extra bed          : Rp " + df.format(biayaExtraBed) + " x " + jumlahMalam + " = Rp " + df.format(biayaExtraBed * jumlahMalam));
        }
        System.out.println("Subtotal           : Rp " + df.format(totalHargaKamar));
        System.out.println("Pajak 10%          : Rp " + df.format(pajak));
        System.out.println("Diskon VIP 15%     : Rp " + df.format(diskon));
        if (denda > 0) System.out.println("Denda kelebihan    : Rp " + df.format(denda));
        System.out.println("TOTAL BAYAR        : Rp " + df.format(totalBayar));

        // 7. Pembayaran
        System.out.println("\nMetode pembayaran:");
        System.out.println("1. Tunai");
        System.out.println("2. Kartu Kredit");
        System.out.print("Pilih (1-2): ");
        int m = sc.nextInt();
        sc.nextLine();

        Pembayaran pembayaran = (m == 1) ? 
            new CashPayment(totalBayar, kamar, tamuVIP) : 
            new CreditCardPayment(totalBayar, kamar, tamuVIP, sc);

        if (pembayaran.prosesBayar()) {
            pembayaran.cetakStruk();
        } else {
            System.out.println("Pembayaran gagal.");
        }

        sc.close();
    }
}
