package sistemperbankan;

import java.time.LocalDate;

public class BankDemo {
    public static void main(String[] args) {
        Nasabah nasabah1 = new Nasabah("NSB001", "Budi Santoso");
        Nasabah nasabah2 = new Nasabah("NSB002", "Siti Aminah");

        Rekening rekening1 = new Rekening("123456789", 1000000);
        Rekening rekening2 = new Rekening("987654321", 500000);
        Rekening rekening3 = new Rekening("555555555", 2000000);

        nasabah1.bukaRekening(rekening1);
        nasabah1.bukaRekening(rekening2);
        nasabah2.bukaRekening(rekening3);

        System.out.println("\n=== Melakukan Transaksi ===");
        
        rekening1.tambahTransaksi(new Transaksi("T001", LocalDate.of(2024, 1, 15), 500000, "kredit"));
        
        rekening1.tambahTransaksi(new Transaksi("T002", LocalDate.of(2024, 1, 20), 200000, "debit"));
        
        rekening3.tambahTransaksi(new Transaksi("T003", LocalDate.of(2024, 1, 25), 1000000, "kredit"));

        System.out.println(nasabah1.getInfoNasabah());
        System.out.println(nasabah2.getInfoNasabah());

        nasabah1.lihatRekening();
        nasabah2.lihatRekening();

        System.out.println("\n=== Cek Saldo Individual ===");
        System.out.println(rekening1.cekSaldo());
        System.out.println(rekening3.cekSaldo());

        System.out.println("\n=== Transaksi Tambahan pada Rekening 2 ===");
        rekening2.tambahTransaksi(new Transaksi("T004", LocalDate.of(2024, 1, 30), 300000, "kredit"));
        System.out.println(rekening2.getInfoRekening());
    }
}