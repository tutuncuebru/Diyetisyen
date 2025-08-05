package Database.Services;

import Database.DB;
import Advisee.Models.AdviseeCreateModel;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Arrays;

// Veri tabanında Kullanici ile ilgili gerekli kodların yapıldığı sınıf
public class AdviseeService {
    private final DB database;
    private final String connectionString;

    public AdviseeService() {
        this.database = new DB();
        this.connectionString = this.database.getConnectionString();
    }
    
    // Kullanici kayıtının yapıldığı fonksiyon
    public boolean addAdvisee(AdviseeCreateModel adviseeCreateModel) {
        try (Connection conn = DriverManager.getConnection(connectionString)) {
            String query = "INSERT INTO Kullanicilar (kullanici_ad, kullanici_soyad, kullanici_d_tarihi, kullanici_boy, kullanici_baslangickilo, kullanici_k_adi, kullanici_k_sifre, kullanici_e_mail, kullanici_aktivite, kullanici_telefon, kullanici_mevcutkilo) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setString(1, adviseeCreateModel.adviseeCreateFirstModel.Name);
                statement.setString(2, adviseeCreateModel.adviseeCreateFirstModel.Surname);
                LocalDate birthday = Utils.Utils.parseBirthdayDB(adviseeCreateModel.adviseeCreateFirstModel.Birthday);
                java.sql.Date sqlBirthday = java.sql.Date.valueOf(birthday);
                statement.setDate(3, sqlBirthday);
                statement.setFloat(4, Float.parseFloat(adviseeCreateModel.adviseeCreateFirstModel.Height.replace(",", ".")));
                statement.setFloat(5, Float.parseFloat(adviseeCreateModel.adviseeCreateFirstModel.Weight.replace(",", ".")));
                statement.setString(6, adviseeCreateModel.adviseeCreateThirdModel.Username);
                statement.setString(7, adviseeCreateModel.adviseeCreateThirdModel.Password);
                statement.setString(8, adviseeCreateModel.adviseeCreateThirdModel.Email);
                statement.setString(9, adviseeCreateModel.adviseeCreateSecondModel.Activity);
                statement.setString(10, adviseeCreateModel.adviseeCreateThirdModel.Tel);
                statement.setFloat(11, Float.parseFloat(adviseeCreateModel.adviseeCreateFirstModel.Weight.replace(",", ".")));
                int rowsInserted = statement.executeUpdate();

                return rowsInserted > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Kullanıcı adına göre kullanıcı tablosundan id döndüren fonksiyon
    public int getIdByUsername(String username){
        try (Connection conn = DriverManager.getConnection(connectionString)) {
                String sql = "SELECT id FROM Kullanicilar WHERE kullanici_k_adi = ?";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, username);
                    try (ResultSet rs = stmt.executeQuery()) {
                        return rs.next()? rs.getInt(1): -1;
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
                return -1;
        }
    }
    
    // Kullanıcı giriş kontrolünü sağlayan fonksiyon
    public boolean loginAdvisee(String username, String password) {
        try (Connection conn = DriverManager.getConnection(connectionString)) {
            String sql = "SELECT id FROM Kullanicilar WHERE kullanici_k_adi=? AND kullanici_k_sifre=?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, username);
                stmt.setString(2, password);
                try (ResultSet rs = stmt.executeQuery()) {
                    return rs.next();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Kullanıcı adının var olup olmadığını kontrol eden fonksiyon
    public boolean controlAdvisee(String username){
        Boolean state;
        try (Connection conn = DriverManager.getConnection(connectionString)) {
            String sql = "SELECT * FROM Kullanicilar WHERE kullanici_k_adi=?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, username);

                try (ResultSet rs = stmt.executeQuery()) {
                    state =  rs.next();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            state = false;
        }
        return state;
    }
    
    // Kullanıcının hastalıklarının kaydedildiği metot
    public boolean addDisease(int[] diesease_list_id, int user_id) {
        try (Connection conn = DriverManager.getConnection(connectionString)) {
            String query = "INSERT INTO Kullanici_Hastalik_Bilgi (kullanici_id, hastalik_id) VALUES (?, ?)";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                for (int hastalik_id : diesease_list_id) {
                    statement.setInt(1, user_id);
                    statement.setInt(2, hastalik_id);
                    statement.addBatch();
                }
                int[] rowsInserted = statement.executeBatch();
                
                return Arrays.stream(rowsInserted).sum() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Kullanıcının alerjilerinin kaydedildiği metot
    public boolean addAlerji(int[] alerji_liste_id, int kullanici_id) {
        try (Connection conn = DriverManager.getConnection(connectionString)) {
            String query = "INSERT INTO Kullanici_Alerjiler_Bilgi (kullanici_id, alerji_id) VALUES (?, ?)";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                for (int alerji_id : alerji_liste_id) {
                    statement.setInt(1, kullanici_id);
                    statement.setInt(2, alerji_id);
                    statement.addBatch(); 
                }
                int[] rowsInserted = statement.executeBatch();

                return Arrays.stream(rowsInserted).sum() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
