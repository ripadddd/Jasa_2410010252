package crud;
//import java.sql.Connection;
//import java.sql.Driver;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.ResultSetMetaData;
//import java.util.LinkedHashMap;
//import java.util.Map;
//import javax.swing.JOptionPane;
//import javax.swing.table.DefaultTableModel;
import java.sql.*;
import javax.swing.JOptionPane;


public class Crud {
    private String username ="root";
    private String password ="";
    private String urlDatabase ="jdbc:mysql://localhost:3306/pendidikan_2410010106";
    public Connection koneksidb;
    public String VAR_NAMA_AREA_RAYON,VAR_ID_MATA_PELAJARAN,VAR_TANGGAL_UJIAN,VAR_HARI_UJIAN,VAR_WAKTU_UJIAN,VAR_NAMA_MATA_PELAJARAN,VAR_PROGRAM_JURUSAN,VAR_ID_USER_MEMBER,
            VAR_ID_JADWAL_UNAS,VAR_KODE_UJI,VAR_JUMLAH_SOAL,VAR_NAMA_PENDEK,VAR_NOMOR_INDUK_SEKOLAH,VAR_JENIS_SEKOLAH,VAR_NAMA_SEKOLAH,VAR_STATUS_SEKOLAH,VAR_ID_AREA_RAYON=null;
    public boolean DUBLIKASIDATA=false;
    
    public Crud(){
        try {
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(urlDatabase, username, password);
            System.out.print("database terkoneksi");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void simpanArea_rayon(int id_area_rayon, String nama_area_rayon){
        
        try {
            String sqlSimpan ="insert into area_rayon (id_area_rayon,nama_area_rayon)"
                    + "value(?,?)";
            String duplikasi= "SELECT*FROM area_rayon WHERE id_area_rayon=?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, id_area_rayon);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_NAMA_AREA_RAYON=data.getString("nama_area_rayon");
                this.DUBLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "data yang dimasukan sudah ada");
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, id_area_rayon);
                perintah.setString(2, nama_area_rayon);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
                this.DUBLIKASIDATA=false;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void saveArea_rayon (int id_area_rayon, String nama_area_rayon){
        try {
            String sql = "INSERT INTO area_rayon (id_area_rayon, nama_area_rayon)value"+
                    "('"+id_area_rayon+"'), ('"+nama_area_rayon+"')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
        } catch (Exception e) {
        }
    }
    
    public void simpanJadwan_unas(String id_jadwal_unas, 
            int id_mata_pelajaran, 
            String tanggal_ujian,
            String hari_ujian,
            String waktu_ujian,
            String nama_mata_pelajaran,
            String program_jurusan,
            int id_user_member){
        
        try {
            String sqlSimpan ="insert into jadwan_unas (id_jadwal_unas, id_mata_pelajaran, tanggal_ujian, hari_ujian, waktu_ujian, nama_mata_pelajaran, program_jurusan, id_user_member)"
                    + "value(?,?,?,?,?,?,?,?)";
            String duplikasi= "SELECT*FROM jadwan_unas WHERE id_jadwal_unas=?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, id_jadwal_unas);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_ID_MATA_PELAJARAN=data.getString("id_mata_pelajaran");
                this.VAR_TANGGAL_UJIAN=data.getString("tanggal_ujian");
                this.VAR_HARI_UJIAN=data.getString("hari_ujian");
                this.VAR_NAMA_MATA_PELAJARAN=data.getString("nama_mata_pelajaran");
                this.VAR_PROGRAM_JURUSAN=data.getString("program_jurusan");
                this.VAR_ID_USER_MEMBER=data.getString("id_user_member");
                this.DUBLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "data yang dimasukan sudah ada");
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, id_jadwal_unas);
                perintah.setInt(2, id_mata_pelajaran);
                perintah.setString(3, tanggal_ujian);
                perintah.setString(4, hari_ujian);
                perintah.setString(5, waktu_ujian);
                perintah.setString(6, nama_mata_pelajaran);
                perintah.setString(7, program_jurusan);
                perintah.setInt(8, id_user_member);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
                    this.DUBLIKASIDATA=false;
            }
            
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void saveJadwan_unas (String id_jadwal_unas, 
            int id_mata_pelajaran, 
            String tanggal_ujian,
            String hari_ujian,
            String waktu_ujian,
            String nama_mata_pelajaran,
            String program_jurusan,
            int id_user_member){
        try {
            String sql = "INSERT INTO area_rayon (id_jadwal, id_mata_pelajaran, tanggal_ujian, hari_ujian, waktu_ujian, nama_mata_pelajaran, program_jurusan, id_user_member)value"+
                    "('"+id_jadwal_unas+"'), ('"+id_mata_pelajaran+"'), ('"+tanggal_ujian+"'), ('"+hari_ujian+"'), ('"+waktu_ujian+"'), ('"+nama_mata_pelajaran+"'), ('"+program_jurusan+"'), ('"+id_user_member+"')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
        } catch (Exception e) {
        }
    }
    
    public void simpanMata_pelajaran(int id_mata_pelajaran,  
            String nama_mata_pelajaran,
            int kode_uji,
            int jumlah_soal,
            String nama_pendek){
        
        try {
            String sqlSimpan ="insert into mata_pelajaran (id_mata_pelajaran, nama_mata_pelajaran, kode_uji, jumlah_soal, nama_pendek)"
                    + "value(?,?,?,?,?)";
            String duplikasi= "SELECT*FROM mata_pelajaran WHERE id_mata_pelajaran=?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, id_mata_pelajaran);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_NAMA_MATA_PELAJARAN=data.getString("nama_mata_pelajaran");
                this.VAR_KODE_UJI=data.getString("kode_uji");
                this.VAR_JUMLAH_SOAL=data.getString("jumlah_soal");
                this.VAR_NAMA_PENDEK=data.getString("nama_pendek");
                this.DUBLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "data yang dimasukan sudah ada");
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, id_mata_pelajaran);
                perintah.setString(2, nama_mata_pelajaran);
                perintah.setInt(3, kode_uji);
                perintah.setInt(4, jumlah_soal);
                perintah.setString(5, nama_pendek);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
                    this.DUBLIKASIDATA=false;
            }           
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void saveMata_pelajaran (int id_mata_pelajaran,  
            String nama_mata_pelajaran,
            int kode_uji,
            int jumlah_soal,
            String nama_pendek){
        try {
            String sql = "INSERT INTO mata_pelajaran (id_mata_pelajaran, nama_mata_pelajaran, kode_uji, jumlah_soal, nama_pendek)value"+
                    "('"+id_mata_pelajaran+"'), ('"+nama_mata_pelajaran+"'), ('"+kode_uji+"'), ('"+jumlah_soal+"'), ('"+nama_pendek+"')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
        } catch (Exception e) {
        }
    }
    
    public void simpanNama_sekolah(int nomor_induk_sekolah,  
            int id_user_member,
            String jenis_sekolah,
            String nama_sekolah,
            String status_sekolah,
            int id_area_rayon){
        
        try {
            String sqlSimpan ="insert into nama_sekolah (nomor_induk_sekolah,id_user_member,jenis_sekolah,nama_sekolah,status_sekolah,id_area_rayon)"
                    + "value(?,?,?,?,?,?)";
            String duplikasi= "SELECT*FROM nama_sekolah WHERE nomor_induk_sekolah =?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, nomor_induk_sekolah);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_ID_USER_MEMBER=data.getString("id_user_member");
                this.VAR_JENIS_SEKOLAH=data.getString("jenis_sekolah");
                this.VAR_NAMA_SEKOLAH=data.getString("nama_sekolah");
                this.VAR_STATUS_SEKOLAH=data.getString("status_sekolah");
                this.VAR_ID_AREA_RAYON=data.getString("id_area_rayon");
                this.DUBLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "data yang dimasukan sudah ada");
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, nomor_induk_sekolah);
                perintah.setInt(2, id_user_member);
                perintah.setString(3, jenis_sekolah);
                perintah.setString(4, nama_sekolah);
                perintah.setString(5, status_sekolah);
                perintah.setInt(6, id_area_rayon);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
                    this.DUBLIKASIDATA=false;
            }                      
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void saveNama_sekolah (int nomor_induk_sekolah,  
            int id_user_member,
            String jenis_sekolah,
            String nama_sekolah,
            String status_sekolah,
            int id_area_rayon){
        try {
            String sql = "INSERT INTO nama_sekolah (nomor_induk_sekolah, id_user_member, jenis_sekolah, nama_sekolah, status_sekolah, id_area_rayon)value"+
                    "('"+nomor_induk_sekolah+"'), ('"+id_user_member+"'), ('"+jenis_sekolah+"'), ('"+nama_sekolah+"'), ('"+status_sekolah+"'), ('"+id_area_rayon+"')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
        } catch (Exception e) {
        }
    }
    
    public void ubahArea_rayon(int id_area_rayon, String nama_area_rayon){
        try {
            String sqlUbah = "UPDATE area_rayon SET nama_area_rayon=? WHERE id_area_rayon=?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(2, id_area_rayon);
            perintah.setString(1, nama_area_rayon);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusArea_rayon(int id){
        
        try {
            String sqlHapus ="delete from area_rayon where id_area_rayon  = ?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil hapus");
            
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void ubahJadwan_unas(String id_jadwal_unas, 
            int id_mata_pelajaran, 
            String tanggal_ujian,
            String hari_ujian,
            String waktu_ujian,
            String nama_mata_pelajaran,
            String program_jurusan,
            int id_user_member){
        try {
            String sqlUbah = "UPDATE jadwan_unas SET id_mata_pelajaran=?, tanggal_ujian=?, hari_ujian=?, waktu_ujian=?, nama_mata_pelajaran=?, program_jurusan=?, id_user_member=? WHERE id_jadwal_unas=?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(8, id_jadwal_unas);
            perintah.setInt(1, id_mata_pelajaran);
            perintah.setString(2, tanggal_ujian);
            perintah.setString(3, hari_ujian);
            perintah.setString(4, waktu_ujian);
            perintah.setString(5, nama_mata_pelajaran);
            perintah.setString(6, program_jurusan);
            perintah.setInt(7, id_user_member);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
     
    public void hapusJadwan_unas(String id_jadwal){
        
        try {
            String sqlHapus ="delete from jadwan_unas where id_jadwal_unas   = ?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, id_jadwal);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil hapus");
            
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void ubahMata_pelajaran(int id_mata_pelajaran,  
            String nama_mata_pelajaran,
            int kode_uji,
            int jumlah_soal,
            String nama_pendek){
        try {
            String sqlUbah = "UPDATE mata_pelajaran SET nama_mata_pelajaran=?, kode_uji=?, jumlah_soal=?, nama_pendek=? WHERE id_mata_pelajaran=?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(5, id_mata_pelajaran);
            perintah.setString(1, nama_mata_pelajaran);
            perintah.setInt(2, kode_uji);
            perintah.setInt(3, jumlah_soal);
            perintah.setString(4, nama_pendek);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusMata_pelajaran(int id_mata_pelajaran){
        
        try {
            String sqlHapus ="delete from mata_pelajaran where id_mata_pelajaran   = ?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, id_mata_pelajaran);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil hapus");
            
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void ubahNama_sekolah(int nomor_induk_sekolah,  
            int id_user_member,
            String jenis_sekolah,
            String nama_sekolah,
            String status_sekolah,
            int id_area_rayon){
        try {
            String sqlUbah = "UPDATE nama_sekolah SET id_user_member=?, jenis_sekolah=?, nama_sekolah=?, status_sekolah=?, id_area_rayon=? WHERE nomor_induk_sekolah=?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(6, nomor_induk_sekolah);
            perintah.setInt(1, id_user_member);
            perintah.setString(2, jenis_sekolah);
            perintah.setString(3, nama_sekolah);
            perintah.setString(4, status_sekolah);
            perintah.setInt(5, id_area_rayon);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusNama_sekolah(int nomor_induk){
        
        try {
            String sqlHapus ="delete from nama_sekolah where nomor_induk_sekolah    = ?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, nomor_induk);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil hapus");
            
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
