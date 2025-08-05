package Database.Services;

import Database.DB;
import Dietitian.Models.DietitianAboutModel;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

// Veri tabanında Diyetisyen ile ilgili gerekli kodların yapıldığı sınıf
public class DietitianService {
    private final DB database;
    private final String connectionString;

    public DietitianService() {
        this.database = new DB();
        this.connectionString = this.database.getConnectionString();
    }
    
    // Model klasörü altında bulunan modele göre verileri çeken ve döndüren metot
    public ArrayList<DietitianAboutModel> getAllAboutModelDiyetisyen() {
        ArrayList<DietitianAboutModel> list = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(connectionString)) {
            String sql = "SELECT id, diyetisyen_ad, diyetisyen_soyad FROM Diyetisyenler";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        int id = rs.getInt("id");
                        String ad = rs.getString("diyetisyen_ad");
                        String soyad = rs.getString("diyetisyen_soyad");

                        DietitianAboutModel DietitianAboutModel = new DietitianAboutModel(id, ad, soyad); 
                        list.add(DietitianAboutModel);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // Diyetisyenin ad ve soyadına göre kimlik numarasını döndüren metot
    public int getIdByDietitianNameAndSurname(String dietitianName, String dietitianSurname){
        try (Connection conn = DriverManager.getConnection(connectionString)) {
            String sql = "SELECT id FROM Diyetisyenler WHERE diyetisyen_ad = ? and diyetisyen_soyad = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, dietitianName);
                stmt.setString(2, dietitianSurname);

                try (ResultSet rs = stmt.executeQuery()) {
                    return rs.next()? rs.getInt(1): -1;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
    
    // Diyetisyenin kullanıcı adına göre id döndüren metodu
    public int getIdByDietitianUsername(String username){
        try (Connection conn = DriverManager.getConnection(connectionString)) {
            String sql = "SELECT id FROM Diyetisyenler WHERE diyetisyen_k_adi = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, username);

                try (ResultSet rs = stmt.executeQuery()) {
                    return rs.next()? rs.getInt(1): -1;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
    
    // Diyetisyenin kullanıcı kayıt Metodu
    public boolean addDietitianAdvisee(int dietitian_id, int user_id){
        try (Connection conn = DriverManager.getConnection(connectionString)) {
            String query = "INSERT INTO Diyetisyen_Kullanicilar (diyetisyen_id, kullanici_id) VALUES (?,?)";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, dietitian_id);
                statement.setInt(2, user_id);
                int rowsInserted = statement.executeUpdate();
                return rowsInserted > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Diyetisyen giriş kontrolünün sağlandığı metot
    public boolean loginDietitian(String username, String password) {
        try (Connection conn = DriverManager.getConnection(connectionString)) {
            String sql = "SELECT * FROM Diyetisyenler WHERE diyetisyen_k_adi = ? AND diyetisyen_k_sifre = ? ";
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

}
