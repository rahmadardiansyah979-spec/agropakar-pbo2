package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Aturan {
    private int idAturan;
    private String kodeAturan;
    private List<Gejala> daftarGejala;
    private Penyakit penyakit;
    private Tanaman tanaman;

    public Aturan() {
        this.daftarGejala = new ArrayList<>();
    }

    public Aturan(int idAturan, String kodeAturan, List<Gejala> daftarGejala, Penyakit penyakit) {
        this.idAturan = idAturan;
        this.kodeAturan = kodeAturan;
        this.daftarGejala = (daftarGejala != null) ? daftarGejala : new ArrayList<>();
        this.penyakit = penyakit;
    }

    public Aturan(int idAturan, String kodeAturan, List<Gejala> daftarGejala, Penyakit penyakit, Tanaman tanaman) {
        this(idAturan, kodeAturan, daftarGejala, penyakit);
        this.tanaman = tanaman;
    }

    public int getIdAturan() {
        return idAturan;
    }

    public void setIdAturan(int idAturan) {
        this.idAturan = idAturan;
    }

    public String getKodeAturan() {
        return kodeAturan;
    }

    public void setKodeAturan(String kodeAturan) {
        this.kodeAturan = kodeAturan;
    }

    public List<Gejala> getDaftarGejala() {
        return daftarGejala;
    }

    public void setDaftarGejala(List<Gejala> daftarGejala) {
        this.daftarGejala = (daftarGejala != null) ? daftarGejala : new ArrayList<>();
    }

    public Penyakit getPenyakit() {
        return penyakit;
    }

    public void setPenyakit(Penyakit penyakit) {
        this.penyakit = penyakit;
    }

    public Tanaman getTanaman() {
        return tanaman;
    }

    public void setTanaman(Tanaman tanaman) {
        this.tanaman = tanaman;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Aturan)) return false;
        Aturan aturan = (Aturan) o;
        if (idAturan > 0 && aturan.idAturan > 0) {
            return idAturan == aturan.idAturan;
        }
        return Objects.equals(kodeAturan, aturan.kodeAturan);
    }

    @Override
    public int hashCode() {
        return idAturan > 0 ? Objects.hash(idAturan) : Objects.hash(kodeAturan);
    }

    @Override
    public String toString() {
        String namaP = (penyakit != null) ? penyakit.getNamaPenyakit() : "-";
        return (kodeAturan != null ? kodeAturan : "Aturan") + " -> " + namaP;
    }
}