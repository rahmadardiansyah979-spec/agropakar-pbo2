
package database;

import java.util.List;
import model.Penyakit;

public class TesPenyakitDAO {

    public static void main(String[] args) {

        PenyakitDAO dao = new PenyakitDAO();

        List<Penyakit> daftar = dao.getSemuaPenyakit();

        System.out.println("DAFTAR PENYAKIT DARI DATABASE");
        System.out.println("-----------------------------");

        for (Penyakit penyakit : daftar) {

            System.out.println(
                penyakit.getKodePenyakit()
                + " - "
                + penyakit.getNamaPenyakit()
            );
        }
    }
}
