package Utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Proje genelinde kullanilan metotlari burada tanımlanmaktadır.
public class Utils {
    
    // Bu metotda icerisine göndermiş olduğunuz veriler tek tek kontrol edilir eğer boş bir değer varsa ona göre değer döndürmektedir.
    public static boolean isEmpty(String... values) {
        for (String value : values) {
            if (value == null || value.trim().isEmpty()) 
                return true;
        }
        return false;
    }
    
    // İçerisine göndermiş olduğunuz emailin, formata uygun olup olmadığı kontrol edilip, geriye değer döndüren metot.
    public static boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        Pattern pattern = Pattern.compile(emailRegex);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }
    
    // Göndermiş olduğumuz iki parametrenin eşit olup olmadığını bize geri değer döndüren metot.
    public static boolean isMatchPassword(String password, String passwordAgain){
        return password.equals(passwordAgain);
    }
    
    // İçerisine göndermiş olduğunuz telefonun numarasinin, formata uygun olup olmadığı kontrol edilip, geriye değer döndüren metot.
    public static boolean isControlTel(String telNo) {
        String telefonNumarasiRegex = "^05\\d{2}-\\d{3}-\\d{4}$";
        Pattern pattern = Pattern.compile(telefonNumarasiRegex);
        Matcher matcher = pattern.matcher(telNo);
        return matcher.matches();
    }
    
    // Elimizde olan bir sayısal verinin float olup olmadığını bize döndüren metot.
    public static boolean isValidFloat(String str) {
        try {
            float floatValue = Float.parseFloat(str.replace(',', '.'));
            return floatValue < 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    // Elimizde olan bir string zamanın uygun zaman koduna çevirip bize döndürenöesini sağlayan metot.
    public static LocalDate parseBirthday(String birthdayStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            return LocalDate.parse(birthdayStr, formatter);
        } catch (Exception e) {
            return null; 
        }
    }
    
    // Elimizde olan bir string zamanın veri tabanına uygun şekile çevrilip kodu bize döndürmesini sağlayan metot.
    public static LocalDate parseBirthdayDB(String birthdayStr) {
        try {
            if (birthdayStr != null && !birthdayStr.isEmpty()) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                LocalDate parsedDate = LocalDate.parse(birthdayStr, formatter);
                String formattedDate = parsedDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                return LocalDate.parse(formattedDate);
            } else {
                return null;
            }
        } catch (Exception e) {
            return null;
        }
    }

}
