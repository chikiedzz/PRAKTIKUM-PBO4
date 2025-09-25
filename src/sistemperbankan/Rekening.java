package sistemperbankan;

import java.util.ArrayList;

public class Rekening {
    private String noRekening;
    private double saldo;
    private ArrayList<Transaksi> daftarTransaksi;

    public Rekening(String noRekening, double saldoAwal) {
        this.noRekening = noRekening;
        this.saldo = saldoAwal;
        this.daftarTransaksi = new ArrayList<Transaksi>();
        
        tambahTransaksi(new Transaksi(
            "SETOR-AWAL", 
            java.time.LocalDate.now(), 
            saldoAwal, 
            "kredit"
        ));
    }

    public String getNoRekening() {
        return noRekening;
    }

    public void setNoRekening(String noRekening) {
        this.noRekening = noRekening;
    }

    public double getSaldo() {
        return saldo;
    }

    public void tambahTransaksi(Transaksi transaksi) {
        daftarTransaksi.add(transaksi);
        
        if (transaksi.getJenis().equalsIgnoreCase("kredit")) {
            saldo += transaksi.getJumlah();
        } else if (transaksi.getJenis().equalsIgnoreCase("debit")) {
            saldo -= transaksi.getJumlah();
        }
    }

    public String cekSaldo() {
        return String.format("Saldo rekening %s: Rp %,.2f", noRekening, saldo);
    }

    public String getInfoRekening() {
        StringBuilder info = new StringBuilder();
        info.append("No Rekening: ").append(noRekening).append("\n");
        info.append("Saldo: Rp ").append(String.format("%,.2f", saldo)).append("\n");
        info.append("Jumlah Transaksi: ").append(daftarTransaksi.size()).append("\n");
        
        if (!daftarTransaksi.isEmpty()) {
            info.append("Riwayat Transaksi:\n");
            for (Transaksi transaksi : daftarTransaksi) {
                info.append("  - ").append(transaksi.getInfoTransaksi()).append("\n");
            }
        } else {
            info.append("Belum ada transaksi\n");
        }
        
        return info.toString();
    }
}