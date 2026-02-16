package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertyReaderUtil {

  public static String getValues(String key){
        FileInputStream fp=null;
      try {
          fp = new FileInputStream(System.getProperty("user.dir")+"/src/main/resources/Properties/Confi.properties");
      } catch (FileNotFoundException e) {
          e.printStackTrace();
      }
      Properties prop = new Properties();
      try {
          prop.load(fp);
      } catch (IOException e) {
          e.printStackTrace();
      }
      return prop.getProperty(key);
  }
}
