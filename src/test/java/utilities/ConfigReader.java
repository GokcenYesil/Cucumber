package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    static Properties properties; // configuration.properties'deki tum key-value'ler yuklendi

    static {

        String dosyaYolu= "configuration.properties";
        try {

            FileInputStream fis= new FileInputStream(dosyaYolu);
            properties= new Properties();
            properties.load(fis);


        } catch (IOException e) {
            System.out.println("properties dosyasi okunamadi");
        }
    } // static blok herseyden once calisir ve
    // configuration.properties dosyasindaki key-value ikililerini properties objesine yukler

    public static String getProperty(String key){

        return properties.getProperty(key);

    }

}
