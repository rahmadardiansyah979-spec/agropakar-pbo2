package model;

import java.util.Objects;

public class Gejala {
    private int idGejala;
    private String kodeGejala;
    private String namaGejala;
    private String deskripsi;

    public Gejala() {
    }

    public Gejala(int idGejala, String kodeGejala, String namaGejala, String deskripsi) {
        this.idGejala = idGejala;
        this.kodeGejala = kodeGejala;
        this.namaGejala = namaGejala;
        this.deskripsi = deskripsi;
    }

    public int getIdGejala() {
        return idGejala;
    }

    public void setIdGejala(int idGejala) {
        this.idGejala = idGejala;
    }

    public String getKodeGejala() {
        return kodeGejala;
    }

    public void setKodeGejala(String kodeGejala) {
        this.kodeGejala = kodeGejala;
    }

    public String getNamaGejala() {
        return namaGejala;
    }

    public void setNamaGejala(String namaGejala) {
        this.namaGejala = namaGejala;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Gejala)) return false;
        Gejala gejala = (Gejala) o;
        if (idGejala > 0 && gejala.idGejala > 0) {
            return idGejala == gejala.idGejala;
        }
        return Objects.equals(kodeGejala, gejala.kodeGejala);
    }

    @Override
    public int hashCode() {
        return idGejala > 0 ? Objects.hash(idGejala) : Objects.hash(kodeGejala);
    }

    @Override
    public String toString() {
        return (kodeGejala != null && !kodeGejala.isBlank())
                ? kodeGejala + " - " + namaGejala
                : namaGejala;
    }
}