
package database;

import java.util.List;

import model.Aturan;
import model.Gejala;

public class TesAturanDAO {

    public static void main(String[] args) {

        AturanDAO dao = new AturanDAO();

        // ID 1 adalah tanaman Cabai
        List<Aturan> daftarAturan =
            dao.getAturanByTanaman(1);

        System.out.println("ATURAN DIAGNOSIS TANAMAN CABAI");
        System.out.println("==============================");

        for (Aturan aturan : daftarAturan) {

            System.out.println(
                "\nKode Aturan: " + aturan.getKodeAturan()
            );

            System.out.println(
                "Penyakit: " +
                aturan.getPenyakit().getNamaPenyakit()
            );

            System.out.println("Gejala:");

            for (Gejala gejala : aturan.getDaftarGejala()) {

                System.out.println(
                    "- " + gejala.getKodeGejala()
                    + " : " + gejala.getNamaGejala()
                );
            }
        }
    }
}
