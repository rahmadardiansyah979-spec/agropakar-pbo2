package pakar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.Aturan;
import model.Gejala;
import model.Penyakit;

public class HasilEvaluasi {
    private final Aturan aturan;
    private final Penyakit penyakit;
    private final List<Gejala> gejalaCocok;
    private final List<Gejala> gejalaKurang;
    private final int jumlahSyarat;
    private final double persentaseKecocokan;
    private final boolean cocokPenuh;

    public HasilEvaluasi(Aturan aturan,
                         List<Gejala> gejalaCocok,
                         List<Gejala> gejalaKurang) {
        this.aturan = aturan;
        this.penyakit = (aturan != null) ? aturan.getPenyakit() : null;
        this.gejalaCocok = (gejalaCocok != null)
                ? new ArrayList<>(gejalaCocok)
                : new ArrayList<>();
        this.gejalaKurang = (gejalaKurang != null)
                ? new ArrayList<>(gejalaKurang)
                : new ArrayList<>();
        this.jumlahSyarat = this.gejalaCocok.size() + this.gejalaKurang.size();
        this.persentaseKecocokan = (this.jumlahSyarat > 0)
                ? (this.gejalaCocok.size() * 100.0) / this.jumlahSyarat
                : 0.0;
        this.cocokPenuh = this.jumlahSyarat > 0 && this.gejalaKurang.isEmpty();
    }

    public Aturan getAturan() {
        return aturan;
    }

    public Penyakit getPenyakit() {
        return penyakit;
    }

    public List<Gejala> getGejalaCocok() {
        return Collections.unmodifiableList(gejalaCocok);
    }

    public List<Gejala> getGejalaKurang() {
        return Collections.unmodifiableList(gejalaKurang);
    }

    public int getJumlahSyarat() {
        return jumlahSyarat;
    }

    public int getJumlahCocok() {
        return gejalaCocok.size();
    }

    public double getPersentaseKecocokan() {
        return persentaseKecocokan;
    }

    public boolean isCocokPenuh() {
        return cocokPenuh;
    }
}