package pakar;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import model.Aturan;
import model.Gejala;
import model.Penyakit;

public class MesinInferensi {

    /**
     * Mengevaluasi seluruh aturan terhadap gejala yang dipilih pengguna,
     * diurutkan dari kecocokan tertinggi.
     */
    public List<HasilEvaluasi> evaluasi(List<Gejala> gejalaDipilih, List<Aturan> daftarAturan) {
        List<HasilEvaluasi> hasilList = new ArrayList<>();
        if (gejalaDipilih == null || gejalaDipilih.isEmpty()
                || daftarAturan == null || daftarAturan.isEmpty()) {
            return hasilList;
        }

        Set<Integer> idGejalaDipilih = new HashSet<>();
        Set<String> kodeGejalaDipilih = new HashSet<>();
        for (Gejala g : gejalaDipilih) {
            if (g == null) {
                continue;
            }
            if (g.getIdGejala() > 0) {
                idGejalaDipilih.add(g.getIdGejala());
            }
            if (g.getKodeGejala() != null && !g.getKodeGejala().isBlank()) {
                kodeGejalaDipilih.add(g.getKodeGejala().trim().toUpperCase(Locale.ROOT));
            }
        }

        if (idGejalaDipilih.isEmpty() && kodeGejalaDipilih.isEmpty()) {
            return hasilList;
        }

        for (Aturan aturan : daftarAturan) {
            if (aturan == null || aturan.getPenyakit() == null) {
                continue;
            }

            List<Gejala> syaratGejala = aturan.getDaftarGejala();
            if (syaratGejala == null || syaratGejala.isEmpty()) {
                continue;
            }

            List<Gejala> cocok = new ArrayList<>();
            List<Gejala> kurang = new ArrayList<>();

            for (Gejala syarat : syaratGejala) {
                if (syarat == null) {
                    continue;
                }
                boolean samaId = syarat.getIdGejala() > 0 && idGejalaDipilih.contains(syarat.getIdGejala());
                String kodeSyarat = syarat.getKodeGejala() != null
                        ? syarat.getKodeGejala().trim().toUpperCase(Locale.ROOT)
                        : "";
                boolean samaKode = !kodeSyarat.isEmpty() && kodeGejalaDipilih.contains(kodeSyarat);

                if (samaId || samaKode) {
                    cocok.add(syarat);
                } else {
                    kurang.add(syarat);
                }
            }

            if (!cocok.isEmpty()) {
                hasilList.add(new HasilEvaluasi(aturan, cocok, kurang));
            }
        }

        hasilList.sort(Comparator
                .comparing(HasilEvaluasi::isCocokPenuh).reversed()
                .thenComparingDouble(HasilEvaluasi::getPersentaseKecocokan).reversed()
                .thenComparingInt(HasilEvaluasi::getJumlahCocok).reversed());

        return hasilList;
    }

    /**
     * Mengembalikan penyakit terbaik:
     * prioritas pertama aturan yang cocok penuh (100% syarat gejala terpenuhi),
     * jika tidak ada yang cocok penuh maka mengembalikan null.
     */
    public Penyakit diagnosa(List<Gejala> gejalaDipilih, List<Aturan> daftarAturan) {
        List<HasilEvaluasi> daftarHasil = evaluasi(gejalaDipilih, daftarAturan);
        for (HasilEvaluasi item : daftarHasil) {
            if (item.isCocokPenuh()) {
                return item.getPenyakit();
            }
        }
        return null;
    }

    /**
     * Mengembalikan penyakit dengan kecocokan tertinggi (cocok penuh atau sebagian),
     * atau null jika sama sekali tidak ada gejala yang cocok.
     */
    public Penyakit diagnosaTerbaik(List<Gejala> gejalaDipilih, List<Aturan> daftarAturan) {
        List<HasilEvaluasi> daftarHasil = evaluasi(gejalaDipilih, daftarAturan);
        if (daftarHasil.isEmpty()) {
            return null;
        }
        return daftarHasil.get(0).getPenyakit();
    }
}