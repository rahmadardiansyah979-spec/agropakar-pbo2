package database;

import java.util.List;

public interface BaseDAO<T> {
    List<T> getSemua();
    boolean tambah(T entitas);
    boolean ubah(T entitas);
    boolean hapus(int id);
}