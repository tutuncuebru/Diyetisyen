package Database;


// Veri tabanıyla ilgili bağlantı kodlarının tutulduğu sınıf
public  class DB {
    private final String dataBaseName= "FitYolculuk";
    private final String user = "fityolculuk";
    private final String password = "Fit_yolculuk1";
    private final String host = "fityolculuk.database.windows.net:1433";
    
    // Burada bize veri tabaniyla ilgili işlem yapmamızı sağlayan bağlantı kodu döndürülmektedir.
    public String getConnectionString(){
        return "jdbc:sqlserver://"+this.host+";databaseName="+this.dataBaseName+";encrypt=true;trustServerCertificate=false;user="+this.user+";password="+this.password;
    }
}