package pakar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import model.Aturan;
import model.Gejala;
import model.Penyakit;

public class PengujianDiagnosa {

    public static void main(String[] args) {
        Gejala g1 = new Gejala(1, "G001", "Daun menguning", "Warna daun berubah menjadi kuning");
        Gejala g2 = new Gejala(2, "G002", "Daun layu", "Daun terlihat lemas dan tidak segar");
        Gejala g3 = new Gejala(3, "G003", "Bercak coklat", "Terdapat bercak coklat pada daun");

        Penyakit p1 = new Penyakit(
                1,
                "P001",
                "Penyakit Layu",
                "Infeksi patogen pada tanaman",
                "Periksa tanaman dan lakukan penanganan sesuai penyebab",
                "Penyakit yang menyebabkan tanaman kehilangan kesegaran"
        );

        Penyakit p2 = new Penyakit(
                2,
                "P002",
                "Bercak Daun",
                "Jamur pada permukaan daun",
                "Pangkas daun terinfeksi dan aplikasikan fungisida sesuai anjuran",
                "Menimbulkan bercak kecoklatan pada daun"
        );

        Aturan aturan1 = new Aturan(1, "R001", Arrays.asList(g1, g2), p1);
        Aturan aturan2 = new Aturan(2, "R002", Arrays.asList(g1, g3), p2);

        List<Aturan> daftarAturan = new ArrayList<>();
        daftarAturan.add(aturan1);
        daftarAturan.add(aturan2);

        List<Gejala> gejalaDipilih = Arrays.asList(g1, g2);

        MesinInferensi mesin = new MesinInferensi();
        List<HasilEvaluasi> semuaEvaluasi = mesin.evaluasi(gejalaDipilih, daftarAturan);

        System.out.println("=== EVALUASI SEMUA ATURAN ===");
        for (HasilEvaluasi ev : semuaEvaluasi) {
            System.out.printf("- %s (%s): %.1f%% cocok (%d/%d gejala), cocokPenuh=%s%n",
                    ev.getPenyakit().getKodePenyakit(),
                    ev.getPenyakit().getNamaPenyakit(),
                    ev.getPersentaseKecocokan(),
                    ev.getJumlahCocok(),
                    ev.getJumlahSyarat(),
                    ev.isCocokPenuh());
        }

        Penyakit hasil = mesin.diagnosa(gejalaDipilih, daftarAturan);
        System.out.println("\n=== HASIL DIAGNOSIS ===");
        System.out.println("--------------------");
        if (hasil != null) {
            System.out.println("Kode Penyakit : " + hasil.getKodePenyakit());
            System.out.println("Nama Penyakit : " + hasil.getNamaPenyakit());
            System.out.println("Penyebab      : " + hasil.getPenyebab());
            System.out.println("Solusi        : " + hasil.getSolusi());
        } else {
            System.out.println("Penyakit tidak ditemukan.");
        }
    }
}