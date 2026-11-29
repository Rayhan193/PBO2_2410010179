package CRUD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class configdb {
    
    private Connection koneksi;
    
    // Method koneksi ke MySQL Laragon
    public Connection getKoneksi() {
        try {
            String url = "jdbc:mysql://localhost:3306/db_penyakit_peternakan";
            String user = "root";
            String password = ""; // Default Laragon tanpa password
            
            // Menggunakan Driver MySQL Connector terbaru
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            koneksi = DriverManager.getConnection(url, user, password);
            System.out.println("Koneksi berhasil ke MySQL Laragon!");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver JDBC tidak ditemukan: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
        return koneksi;
    }
    
    // Method memasukkan / simpan data ke database
    public void simpanpenyakit(String kd, String idp, String np, String peng){
        try {
            // 2. Pastikan koneksi sudah aktif sebelum menjalankan query
            if (koneksi == null || koneksi.isClosed()) {
                getKoneksi();
            }
            
            String sqlsimpan = "insert into penyakit (id, idpenyakit, namapenyakit, pengendalian) values(?,?,?,?)";
            PreparedStatement perintah = koneksi.prepareStatement(sqlsimpan);
            perintah.setString(1, kd);
            perintah.setString(2, idp);
            perintah.setString(3, np);
            perintah.setString(4, peng);
            perintah.executeUpdate();
            System.out.println("Data penyakit berhasil disimpan!");
        } catch (SQLException e) {
            // 3. Tampilkan pesan error jika gagal simpan
            System.err.println("Gagal simpan data penyakit: " + e.getMessage());
        }
    }
    
    public void ubahpenyakit(String kd, String idp, String np, String peng){
        try {
            // 2. Pastikan koneksi sudah aktif sebelum menjalankan query
            if (koneksi == null || koneksi.isClosed()) {
                getKoneksi();
            }
            
            String sqlubah = "update penyakit set idpenyakit = ?, namapenyakit = ?, pengendalian = ? where id = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sqlubah);
            perintah.setString(4, kd);
            perintah.setString(1, idp);
            perintah.setString(2, np);
            perintah.setString(3, peng);
            perintah.executeUpdate();
            System.out.println("Data penyakit berhasil diubah!");
        } catch (SQLException e) {
            // 3. Tampilkan pesan error jika gagal simpan
            System.err.println("Gagal ubah data penyakit: " + e.getMessage());
        }
    }
    
    public void hapuspenyakit(String kd){
        try {
            if (koneksi == null || koneksi.isClosed()) {
                getKoneksi();
            }
            
            String sqlubah = "Delete from penyakit where id = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sqlubah);
            perintah.setString(1, kd);
            perintah.executeUpdate();
            System.out.println("Data berhasil dihapus!");
        } catch (SQLException e) {
            // Tampilkan pesan error jika gagal ubah
            System.err.println("Gagal hapus data penyakit: " + e.getMessage());
        }
    }
    
    public void simpanadmin(String id, String fn, String usn, String pass){
        try {
            // 2. Pastikan koneksi sudah aktif sebelum menjalankan query
            if (koneksi == null || koneksi.isClosed()) {
                getKoneksi();
            }
            
            String sqlsimpan = "insert into admin (id, fullname, username, password) values(?,?,?,?)";
            PreparedStatement perintah = koneksi.prepareStatement(sqlsimpan);
            perintah.setString(1, id);
            perintah.setString(2, fn);
            perintah.setString(3, usn);
            perintah.setString(4, pass);
            perintah.executeUpdate();
            System.out.println("Data admin berhasil disimpan!");
        } catch (SQLException e) {
            // 3. Tampilkan pesan error jika gagal simpan
            System.err.println("Gagal simpan data admin: " + e.getMessage());
        }
    }
    
    public void ubahadmin(String id, String fn, String usn, String pass){
        try {
            // 2. Pastikan koneksi sudah aktif sebelum menjalankan query
            if (koneksi == null || koneksi.isClosed()) {
                getKoneksi();
            }
            
            String sqlubah = "update admin set fullname = ?, username = ?, password = ? where id = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sqlubah);
            perintah.setString(4, id);
            perintah.setString(1, fn);
            perintah.setString(2, usn);
            perintah.setString(3, pass);
            perintah.executeUpdate();
            System.out.println("Data admin berhasil diubah!");
        } catch (SQLException e) {
            // 3. Tampilkan pesan error jika gagal simpan
            System.err.println("Gagal ubah data admin: " + e.getMessage());
        }
    }
    
    public void hapusadmin(String id){
        try {
            if (koneksi == null || koneksi.isClosed()) {
                getKoneksi();
            }
            
            String sqlubah = "Delete from admin where id = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sqlubah);
            perintah.setString(1, id);
            perintah.executeUpdate();
            System.out.println("Data berhasil dihapus!");
        } catch (SQLException e) {
            // Tampilkan pesan error jika gagal ubah
            System.err.println("Gagal hapus data admin: " + e.getMessage());
        }
    }
    
    public void simpangejala(String id, String idg, String gjl, String idAdmin, String idPenyakit){
        try {
            // 2. Pastikan koneksi sudah aktif sebelum menjalankan query
            if (koneksi == null || koneksi.isClosed()) {
                getKoneksi();
            }
            
            String sqlsimpan = "insert into gejala (id, idgejala, gejala, id_admin, id_penyakit) values(?,?,?,?,?)";
            PreparedStatement perintah = koneksi.prepareStatement(sqlsimpan);
            perintah.setString(1, id);
            perintah.setString(2, idg);
            perintah.setString(3, gjl);
            perintah.setString(4, idAdmin);
            perintah.setString(5, idPenyakit);
            perintah.executeUpdate();
            System.out.println("Data gejala berhasil disimpan!");
        } catch (SQLException e) {
            // 3. Tampilkan pesan error jika gagal simpan
            System.err.println("Gagal simpan data gejala: " + e.getMessage());
        }
    }
    
    public void ubahgejala(String id, String idg, String gjl, String idAdmin, String idPenyakit){
        try {
            // 2. Pastikan koneksi sudah aktif sebelum menjalankan query
            if (koneksi == null || koneksi.isClosed()) {
                getKoneksi();
            }
            
            String sqlubah = "update gejala set idgejala = ?, gejala = ?, id_admin = ?, id_penyakit = ? where id = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sqlubah);
            perintah.setString(5, id);
            perintah.setString(1, idg);
            perintah.setString(2, gjl);
            perintah.setString(3, idAdmin);
            perintah.setString(4, idPenyakit);
            perintah.executeUpdate();
            System.out.println("Data gejala berhasil diubah!");
        } catch (SQLException e) {
            // 3. Tampilkan pesan error jika gagal simpan
            System.err.println("Gagal ubah data gejala: " + e.getMessage());
        }
    }
    public void hapusgejala(String id){
        try {
            if (koneksi == null || koneksi.isClosed()) {
                getKoneksi();
            }
            
            String sqlubah = "Delete from gejala where id = ?";
            PreparedStatement perintah = koneksi.prepareStatement(sqlubah);
            perintah.setString(1, id);
            perintah.executeUpdate();
            System.out.println("Data berhasil dihapus!");
        } catch (SQLException e) {
            // Tampilkan pesan error jika gagal ubah
            System.err.println("Gagal hapus data gejala: " + e.getMessage());
        }
    }
}