package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Gejala;

public class GejalaDAO implements BaseDAO<Gejala> {

    public List<Gejala> getSemuaGejala() {
        List<Gejala> daftarGejala = new ArrayList<>();
        String sql = "SELECT id_gejala, kode_gejala, nama_gejala, deskripsi FROM gejala ORDER BY id_gejala ASC";

        Connection koneksi = Koneksi.getKoneksi();
        if (koneksi == null) {
            System.err.println("Koneksi database gagal saat mengambil data gejala.");
            return daftarGejala;
        }

        try (Connection conn = koneksi;
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Gejala gejala = new Gejala(
                        rs.getInt("id_gejala"),
                        rs.getString("kode_gejala"),
                        rs.getString("nama_gejala"),
                        rs.getString("deskripsi")
                );
                daftarGejala.add(gejala);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil data gejala: " + e.getMessage());
        }

        return daftarGejala;
    }

    public boolean tambahGejala(String kodeGejala, String namaGejala, String deskripsi) {
        String sql = "INSERT INTO gejala (kode_gejala, nama_gejala, deskripsi) VALUES (?, ?, ?)";
        Connection koneksi = Koneksi.getKoneksi();
        if (koneksi == null) {
            System.err.println("Koneksi database gagal saat menambahkan gejala.");
            return false;
        }

        try (Connection conn = koneksi;
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kodeGejala);
            ps.setString(2, namaGejala);
            ps.setString(3, deskripsi);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menambahkan gejala: " + e.getMessage());
            return false;
        }
    }

    public boolean ubahGejala(int idGejala, String kodeGejala, String namaGejala, String deskripsi) {
        String sql = "UPDATE gejala SET kode_gejala = ?, nama_gejala = ?, deskripsi = ? WHERE id_gejala = ?";
        Connection koneksi = Koneksi.getKoneksi();
        if (koneksi == null) {
            System.err.println("Koneksi database gagal saat mengubah gejala.");
            return false;
        }

        try (Connection conn = koneksi;
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kodeGejala);
            ps.setString(2, namaGejala);
            ps.setString(3, deskripsi);
            ps.setInt(4, idGejala);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal mengubah gejala: " + e.getMessage());
            return false;
        }
    }

    public boolean hapusGejala(int idGejala) {
        String sql = "DELETE FROM gejala WHERE id_gejala = ?";
        Connection koneksi = Koneksi.getKoneksi();
        if (koneksi == null) {
            System.err.println("Koneksi database gagal saat menghapus gejala.");
            return false;
        }

        try (Connection conn = koneksi;
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idGejala);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menghapus gejala: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Gejala> getSemua() {
        return getSemuaGejala();
    }

    @Override
    public boolean tambah(Gejala entitas) {
        return entitas != null
                && tambahGejala(entitas.getKodeGejala(), entitas.getNamaGejala(), entitas.getDeskripsi());
    }

    @Override
    public boolean ubah(Gejala entitas) {
        return entitas != null
                && ubahGejala(entitas.getIdGejala(), entitas.getKodeGejala(), entitas.getNamaGejala(), entitas.getDeskripsi());
    }

    @Override
    public boolean hapus(int id) {
        return hapusGejala(id);
    }
}