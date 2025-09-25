package sistemperbankan;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Transaksi {
    private String idTransaksi;
    private LocalDate tanggal;
    private double jumlah;
    private String jenis; 

    public Transaksi(String idTransaksi, LocalDate tanggal, double jumlah, String jenis) {
        this.idTransaksi = idTransaksi;
        this.tanggal = tanggal;
        this.jumlah = jumlah;
        this.jenis = jenis;
    }

    public String getIdTransaksi() {
        return idTransaksi;
    }

    public void setIdTransaksi(String idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }

    public double getJumlah() {
        return jumlah;
    }

    public void setJumlah(double jumlah) {
        this.jumlah = jumlah;
    }

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public String getInfoTransaksi() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return String.format("ID: %s | Tanggal: %s | %s: Rp %,.2f", 
                           idTransaksi, tanggal.format(formatter), jenis, jumlah);
    }
}