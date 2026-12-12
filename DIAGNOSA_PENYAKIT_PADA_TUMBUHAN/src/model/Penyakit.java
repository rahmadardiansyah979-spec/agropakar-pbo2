package model;

import java.util.Objects;

public class Penyakit {
    private int idPenyakit;
    private String kodePenyakit;
    private String namaPenyakit;
    private String penyebab;
    private String solusi;
    private String deskripsi;

    public Penyakit() {
    }

    public Penyakit(int idPenyakit, String kodePenyakit, String namaPenyakit,
                    String penyebab, String solusi, String deskripsi) {
        this.idPenyakit = idPenyakit;
        this.kodePenyakit = kodePenyakit;
        this.namaPenyakit = namaPenyakit;
        this.penyebab = penyebab;
        this.solusi = solusi;
        this.deskripsi = deskripsi;
    }

    public int getIdPenyakit() {
        return idPenyakit;
    }

    public void setIdPenyakit(int idPenyakit) {
        this.idPenyakit = idPenyakit;
    }

    public String getKodePenyakit() {
        return kodePenyakit;
    }

    public void setKodePenyakit(String kodePenyakit) {
        this.kodePenyakit = kodePenyakit;
    }

    public String getNamaPenyakit() {
        return namaPenyakit;
    }

    public void setNamaPenyakit(String namaPenyakit) {
        this.namaPenyakit = namaPenyakit;
    }

    public String getPenyebab() {
        return penyebab;
    }

    public void setPenyebab(String penyebab) {
        this.penyebab = penyebab;
    }

    public String getSolusi() {
        return solusi;
    }

    public void setSolusi(String solusi) {
        this.solusi = solusi;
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
        if (!(o instanceof Penyakit)) return false;
        Penyakit penyakit = (Penyakit) o;
        if (idPenyakit > 0 && penyakit.idPenyakit > 0) {
            return idPenyakit == penyakit.idPenyakit;
        }
        return Objects.equals(kodePenyakit, penyakit.kodePenyakit);
    }

    @Override
    public int hashCode() {
        return idPenyakit > 0 ? Objects.hash(idPenyakit) : Objects.hash(kodePenyakit);
    }

    @Override
    public String toString() {
        return (kodePenyakit != null && !kodePenyakit.isBlank())
                ? kodePenyakit + " - " + namaPenyakit
                : namaPenyakit;
    }
}