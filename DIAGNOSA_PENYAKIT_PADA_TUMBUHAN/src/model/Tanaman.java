package model;

import java.util.Objects;

public class Tanaman {
    private int idTanaman;
    private String namaTanaman;
    private String deskripsi;

    public Tanaman() {
    }

    public Tanaman(int idTanaman, String namaTanaman, String deskripsi) {
        this.idTanaman = idTanaman;
        this.namaTanaman = namaTanaman;
        this.deskripsi = deskripsi;
    }

    public int getIdTanaman() {
        return idTanaman;
    }

    public void setIdTanaman(int idTanaman) {
        this.idTanaman = idTanaman;
    }

    public String getNamaTanaman() {
        return namaTanaman;
    }

    public void setNamaTanaman(String namaTanaman) {
        this.namaTanaman = namaTanaman;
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
        if (!(o instanceof Tanaman)) return false;
        Tanaman tanaman = (Tanaman) o;
        if (idTanaman > 0 && tanaman.idTanaman > 0) {
            return idTanaman == tanaman.idTanaman;
        }
        return Objects.equals(namaTanaman, tanaman.namaTanaman);
    }

    @Override
    public int hashCode() {
        return idTanaman > 0 ? Objects.hash(idTanaman) : Objects.hash(namaTanaman);
    }

    @Override
    public String toString() {
        return namaTanaman;
    }
}