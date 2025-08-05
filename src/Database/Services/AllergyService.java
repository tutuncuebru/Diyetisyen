package Database.Services;

import Database.DB;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Veri tabanında alerji ile ilgili gerekli kodların yapıldığı sınıf
public class AllergyService {
    
    private final DB database;
    private final String connectionString;
    
    public AllergyService() {
        this.database = new DB();
        this.connectionString = this.database.getConnectionString();
    }
    
    // Alerji tablosundan alerji adlarını bir listeye atırıp geri döndüren fonksiyon
    public ArrayList<String> getAllNameAllergy() {
        ArrayList<String> resultList = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(connectionString)) {
            String sql = "SELECT alerji_ad FROM Alerjiler";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        String allergyName = rs.getString("alerji_ad");
                        resultList.add(allergyName);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return resultList;
    }
    
    // Alerji ID'sini alınan alerji adına göre döndüren fonksiyon
    public int getIdAllergyName(String AllergyName){
        try (Connection conn = DriverManager.getConnection(connectionString)) {
            String sql = "SELECT id FROM Alerjiler WHERE alerji_ad = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, AllergyName);
                try (ResultSet rs = stmt.executeQuery()) {
                    return rs.next()? rs.getInt(1): -1;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        }
    }
    
    // Alerjı adları listesini getIdAllergyName fonksiyonuna göndererek dönen ID'leri bir listeye ekleyip döndüren fonksiyon
    public int[] getIdByAlerjiName(List<Object> allergiesNames) {
        int[] ids = new int[allergiesNames.size()];
        for (int i = 0; i < allergiesNames.size(); i++) {
            Object allergyName = allergiesNames.get(i);
            if (allergyName instanceof String name) {
                ids[i] = getIdAllergyName(name);
            } else {
                ids[i] = 0; 
            }
        }
        return ids;
    }
}
