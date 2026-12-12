package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Penyakit;

public class PenyakitDAO implements BaseDAO<Penyakit> {

    public List<Penyakit> getSemuaPenyakit() {
        List<Penyakit> daftarPenyakit = new ArrayList<>();
        String sql = "SELECT id_penyakit, kode_penyakit, nama_penyakit, penyebab, solusi, deskripsi FROM penyakit ORDER BY id_penyakit ASC";

        Connection koneksi = Koneksi.getKoneksi();
        if (koneksi == null) {
            return daftarPenyakit;
        }

        try (Connection conn = koneksi;
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Penyakit penyakit = new Penyakit(
                        rs.getInt("id_penyakit"),
                        rs.getString("kode_penyakit"),
                        rs.getString("nama_penyakit"),
                        rs.getString("penyebab"),
                        rs.getString("solusi"),
                        rs.getString("deskripsi")
                );
                daftarPenyakit.add(penyakit);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil data penyakit: " + e.getMessage());
        }

        return daftarPenyakit;
    }

    public boolean tambahPenyakit(String kode, String nama, String penyebab, String solusi, String deskripsi) {
        String sql = "INSERT INTO penyakit (kode_penyakit, nama_penyakit, penyebab, solusi, deskripsi) VALUES (?, ?, ?, ?, ?)";
        Connection koneksi = Koneksi.getKoneksi();
        if (koneksi == null) {
            return false;
        }

        try (Connection conn = koneksi;
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);
            ps.setString(2, nama);
            ps.setString(3, penyebab);
            ps.setString(4, solusi);
            ps.setString(5, deskripsi);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menambah penyakit: " + e.getMessage());
            return false;
        }
    }

    public boolean ubahPenyakit(int id, String kode, String nama, String penyebab, String solusi, String deskripsi) {
        String sql = "UPDATE penyakit SET kode_penyakit = ?, nama_penyakit = ?, penyebab = ?, solusi = ?, deskripsi = ? WHERE id_penyakit = ?";
        Connection koneksi = Koneksi.getKoneksi();
        if (koneksi == null) {
            return false;
        }

        try (Connection conn = koneksi;
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);
            ps.setString(2, nama);
            ps.setString(3, penyebab);
            ps.setString(4, solusi);
            ps.setString(5, deskripsi);
            ps.setInt(6, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal mengubah penyakit: " + e.getMessage());
            return false;
        }
    }

    public boolean hapusPenyakit(int id) {
        String sql = "DELETE FROM penyakit WHERE id_penyakit = ?";
        Connection koneksi = Koneksi.getKoneksi();
        if (koneksi == null) {
            return false;
        }

        try (Connection conn = koneksi;
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menghapus penyakit: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Penyakit> getSemua() {
        return getSemuaPenyakit();
    }

    @Override
    public boolean tambah(Penyakit entitas) {
        return entitas != null && tambahPenyakit(
                entitas.getKodePenyakit(),
                entitas.getNamaPenyakit(),
                entitas.getPenyebab(),
                entitas.getSolusi(),
                entitas.getDeskripsi()
        );
    }

    @Override
    public boolean ubah(Penyakit entitas) {
        return entitas != null && ubahPenyakit(
                entitas.getIdPenyakit(),
                entitas.getKodePenyakit(),
                entitas.getNamaPenyakit(),
                entitas.getPenyebab(),
                entitas.getSolusi(),
                entitas.getDeskripsi()
        );
    }

    @Override
    public boolean hapus(int id) {
        return hapusPenyakit(id);
    }
}