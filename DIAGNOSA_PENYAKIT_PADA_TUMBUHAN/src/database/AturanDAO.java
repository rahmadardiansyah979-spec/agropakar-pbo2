package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import model.Aturan;
import model.Gejala;
import model.Penyakit;

public class AturanDAO {

    private static final String BASE_QUERY =
            "SELECT a.id_aturan, a.kode_aturan, " +
            "p.id_penyakit, p.kode_penyakit, p.nama_penyakit, p.penyebab, p.solusi, p.deskripsi AS deskripsi_penyakit, " +
            "g.id_gejala, g.kode_gejala, g.nama_gejala, g.deskripsi AS deskripsi_gejala " +
            "FROM aturan a " +
            "JOIN penyakit p ON a.id_penyakit = p.id_penyakit " +
            "JOIN detail_aturan d ON a.id_aturan = d.id_aturan " +
            "JOIN gejala g ON d.id_gejala = g.id_gejala ";

    public List<Aturan> getSemuaAturan() {
        return ambilAturan(null);
    }

    public List<Aturan> getAturanByTanaman(int idTanaman) {
        return ambilAturan(idTanaman);
    }

    public List<Aturan> ambilAturan(Integer idTanaman) {
        Map<Integer, Aturan> petaAturan = new LinkedHashMap<>();
        StringBuilder sql = new StringBuilder(BASE_QUERY);

        if (idTanaman != null) {
            sql.append("WHERE a.id_tanaman = ? ");
        }
        sql.append("ORDER BY a.id_aturan, g.id_gejala");

        Connection koneksi = Koneksi.getKoneksi();
        if (koneksi == null) {
            System.err.println("Koneksi database gagal saat mengambil data aturan.");
            return new ArrayList<>();
        }

        try (Connection conn = koneksi;
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            if (idTanaman != null) {
                ps.setInt(1, idTanaman);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int idAturan = rs.getInt("id_aturan");
                    Aturan aturan = petaAturan.get(idAturan);

                    if (aturan == null) {
                        Penyakit penyakit = new Penyakit(
                                rs.getInt("id_penyakit"),
                                rs.getString("kode_penyakit"),
                                rs.getString("nama_penyakit"),
                                rs.getString("penyebab"),
                                rs.getString("solusi"),
                                rs.getString("deskripsi_penyakit")
                        );
                        aturan = new Aturan(
                                idAturan,
                                rs.getString("kode_aturan"),
                                new ArrayList<>(),
                                penyakit
                        );
                        petaAturan.put(idAturan, aturan);
                    }

                    if (aturan.getDaftarGejala() == null) {
                        aturan.setDaftarGejala(new ArrayList<>());
                    }

                    Gejala gejala = new Gejala(
                            rs.getInt("id_gejala"),
                            rs.getString("kode_gejala"),
                            rs.getString("nama_gejala"),
                            rs.getString("deskripsi_gejala")
                    );
                    aturan.getDaftarGejala().add(gejala);
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil data aturan: " + e.getMessage());
        }

        return new ArrayList<>(petaAturan.values());
    }
}