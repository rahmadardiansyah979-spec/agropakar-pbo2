package database;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Koneksi {
    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/diagnosa_tumbuhan?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "";

    private static final String URL;
    private static final String USER;
    private static final String PASSWORD;

    static {
        Properties props = new Properties();
        try (InputStream in = Koneksi.class.getResourceAsStream("/db.properties")) {
            if (in != null) {
                props.load(in);
            }
        } catch (IOException e) {
            System.err.println("Peringatan: gagal memuat /db.properties: " + e.getMessage());
        }

        URL = resolveConfig("DB_URL", props, "db.url", DEFAULT_URL);
        USER = resolveConfig("DB_USER", props, "db.user", DEFAULT_USER);
        PASSWORD = resolveConfig("DB_PASSWORD", props, "db.password", DEFAULT_PASSWORD);
    }

    private static String resolveConfig(String envKey, Properties props, String propKey, String fallback) {
        String envVal = System.getenv(envKey);
        if (envVal != null && !envVal.isBlank()) {
            return envVal.trim();
        }
        String propVal = props.getProperty(propKey);
        if (propVal != null && !propVal.isBlank()) {
            return propVal.trim();
        }
        return fallback;
    }

    public static Connection getKoneksi() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.err.println("Driver MySQL JDBC tidak ditemukan: " + e.getMessage());
            return null;
        } catch (SQLException e) {
            System.err.println("Koneksi database gagal: " + e.getMessage());
            return null;
        }
    }

    public static void main(String[] args) {
        Connection koneksi = getKoneksi();
        if (koneksi != null) {
            System.out.println("Koneksi ke database berhasil!");
            try {
                koneksi.close();
                System.out.println("Koneksi berhasil ditutup.");
            } catch (SQLException e) {
                System.err.println("Gagal menutup koneksi: " + e.getMessage());
            }
        }
    }
}