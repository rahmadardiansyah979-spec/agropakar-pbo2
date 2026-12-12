package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Tanaman;

public class TanamanDAO implements BaseDAO<Tanaman> {

    public List<Tanaman> getSemuaTanaman() {
        List<Tanaman> daftarTanaman = new ArrayList<>();
        String sql = "SELECT id_tanaman, nama_tanaman, deskripsi FROM tanaman ORDER BY id_tanaman ASC";

        Connection koneksi = Koneksi.getKoneksi();
        if (koneksi == null) {
            System.err.println("Koneksi database gagal saat mengambil data tanaman.");
            return daftarTanaman;
        }

        try (Connection conn = koneksi;
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Tanaman tanaman = new Tanaman(
                        rs.getInt("id_tanaman"),
                        rs.getString("nama_tanaman"),
                        rs.getString("deskripsi")
                );
                daftarTanaman.add(tanaman);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil data tanaman: " + e.getMessage());
        }

        return daftarTanaman;
    }

    public boolean tambahTanaman(String namaTanaman, String deskripsi) {
        String sql = "INSERT INTO tanaman (nama_tanaman, deskripsi) VALUES (?, ?)";
        Connection koneksi = Koneksi.getKoneksi();
        if (koneksi == null) {
            System.err.println("Koneksi database gagal saat menambahkan tanaman.");
            return false;
        }

        try (Connection conn = koneksi;
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, namaTanaman);
            ps.setString(2, deskripsi);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menambahkan tanaman: " + e.getMessage());
            return false;
        }
    }

    public boolean ubahTanaman(int idTanaman, String namaTanaman, String deskripsi) {
        String sql = "UPDATE tanaman SET nama_tanaman = ?, deskripsi = ? WHERE id_tanaman = ?";
        Connection koneksi = Koneksi.getKoneksi();
        if (koneksi == null) {
            System.err.println("Koneksi database gagal saat mengubah tanaman.");
            return false;
        }

        try (Connection conn = koneksi;
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, namaTanaman);
            ps.setString(2, deskripsi);
            ps.setInt(3, idTanaman);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal mengubah tanaman: " + e.getMessage());
            return false;
        }
    }

    public boolean hapusTanaman(int idTanaman) {
        String sql = "DELETE FROM tanaman WHERE id_tanaman = ?";
        Connection koneksi = Koneksi.getKoneksi();
        if (koneksi == null) {
            System.err.println("Koneksi database gagal saat menghapus tanaman.");
            return false;
        }

        try (Connection conn = koneksi;
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idTanaman);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menghapus tanaman: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Tanaman> getSemua() {
        return getSemuaTanaman();
    }

    @Override
    public boolean tambah(Tanaman entitas) {
        return entitas != null && tambahTanaman(entitas.getNamaTanaman(), entitas.getDeskripsi());
    }

    @Override
    public boolean ubah(Tanaman entitas) {
        return entitas != null && ubahTanaman(entitas.getIdTanaman(), entitas.getNamaTanaman(), entitas.getDeskripsi());
    }

    @Override
    public boolean hapus(int id) {
        return hapusTanaman(id);
    }

    public static void main(String[] args) {
        TanamanDAO dao = new TanamanDAO();
        List<Tanaman> daftar = dao.getSemuaTanaman();

        System.out.println("DAFTAR TANAMAN DARI DATABASE");
        System.out.println("----------------------------");
        if (daftar.isEmpty()) {
            System.out.println("Tidak ada data tanaman atau koneksi gagal.");
        } else {
            for (Tanaman t : daftar) {
                System.out.println(t.getIdTanaman() + " - " + t.getNamaTanaman() + " - " + t.getDeskripsi());
            }
        }
    }
}