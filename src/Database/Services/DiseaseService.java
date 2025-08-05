package Database.Services;

import Database.DB;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Veri tabanında hastalık ile ilgili gerekli kodların yapıldığı sınıf
public class DiseaseService {
    
    private final DB database;
    private final String connectionString;
    
    public DiseaseService() {
        this.database = new DB();
        this.connectionString = this.database.getConnectionString();
    }
    
    // Hastalık tablosundan hastalik adlarını bir listeye atırıp geri döndüren fonksiyon
    public ArrayList<String> getAllNameDiease() {
        ArrayList<String> resultList  = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(connectionString)) {
            String sql = "SELECT hastalik_adi FROM Hastaliklar";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        String diseaseName = rs.getString("hastalik_adi");
                        resultList.add(diseaseName);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultList;
    }
    
    // Hastalığın ID'sini alınan hastalık adına göre döndüren fonksiyon
    public int getIdByDiseaseName(String diseaseName){
        try (Connection conn = DriverManager.getConnection(connectionString)) {
            String sql = "SELECT id FROM Hastaliklar WHERE hastalik_adi = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, diseaseName);
                try (ResultSet rs = stmt.executeQuery()) {
                    return rs.next()? rs.getInt(1): 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return -1;
    }
    
    // Hastalık adları listesini getIdByDiseaseName fonksiyonuna göndererek dönen ID'leri bir listeye ekleyip döndüren fonksiyon
    public int[] getIdListByNameList(List<Object> diseasenames) {
        int[] ids = new int[diseasenames.size()];
        for (int i = 0; i < diseasenames.size(); i++) {
            Object diseasename = diseasenames.get(i);
            if (diseasename instanceof String name) {
                ids[i] = getIdByDiseaseName(name);
            } else {
                ids[i] = 0; 
            }
        }
        return ids;
    }
}
