package Utils;

import java.io.File;
import java.io.FileInputStream;
import java.util.Date;
import java.util.Properties;

public class ConfigReader {

    public Properties initProperties(){
        Properties properties = new Properties();
        File file = new File("/Users/vishnuvardhanmuthumula/Desktop/IdeaProjects/CucumberBDDTutorial/src/test/resources/Config/Config.properties");
       try {
           FileInputStream fileInputStream = new FileInputStream(file);
           properties.load(fileInputStream);
       }
       catch (Exception e){
           System.out.println(e);
       }

       return properties;

    }

}
