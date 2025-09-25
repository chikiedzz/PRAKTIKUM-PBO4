package sistemperbankan;

import java.util.ArrayList;

public class Nasabah {
    private String idNasabah;
    private String nama;
    private ArrayList<Rekening> daftarRekening;

    public Nasabah(String idNasabah, String nama) {
        this.idNasabah = idNasabah;
        this.nama = nama;
        this.daftarRekening = new ArrayList<Rekening>();
    }

    public String getIdNasabah() {
        return idNasabah;
    }

    public void setIdNasabah(String idNasabah) {
        this.idNasabah = idNasabah;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void bukaRekening(Rekening rekening) {
        daftarRekening.add(rekening);
        System.out.println("Rekening " + rekening.getNoRekening() + " berhasil dibuka untuk " + nama);
    }

    public void lihatRekening() {
        System.out.println("\n=== Daftar Rekening Nasabah: " + nama + " ===");
        if (daftarRekening.isEmpty()) {
            System.out.println("Belum memiliki rekening");
        } else {
            for (int i = 0; i < daftarRekening.size(); i++) {
                System.out.println((i + 1) + ". " + daftarRekening.get(i).cekSaldo());
            }
        }
    }

    public String getInfoNasabah() {
        StringBuilder info = new StringBuilder();
        info.append("=== Informasi Nasabah ===\n");
        info.append("ID Nasabah: ").append(idNasabah).append("\n");
        info.append("Nama: ").append(nama).append("\n");
        info.append("Jumlah Rekening: ").append(daftarRekening.size()).append("\n");
        
        if (!daftarRekening.isEmpty()) {
            info.append("\n=== Detail Rekening ===\n");
            for (Rekening rekening : daftarRekening) {
                info.append(rekening.getInfoRekening()).append("\n");
            }
        }
        
        return info.toString();
    }

    public Rekening getRekening(String noRekening) {
        for (Rekening rekening : daftarRekening) {
            if (rekening.getNoRekening().equals(noRekening)) {
                return rekening;
            }
        }
        return null;
    }
}