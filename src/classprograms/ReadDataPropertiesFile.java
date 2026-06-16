package classprograms;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadDataPropertiesFile {

    private static String applicationURl;

    public static void main(String[]args) throws IOException {
        // locate file using FileInputStream
        FileInputStream myfile=new FileInputStream("C:\\Users\\lenovo\\IdeaProjects\\Automation\\application.properties");
        //create an object of Properties class
        Properties properties=new Properties();
        //load file using properties object
           properties.load(myfile);

        //read data
             String applicationURl= properties.getProperty("URL");
             System.out.println("application url is:"+applicationURl);

        String applicationEnv=properties.getProperty("env");
        System.out.println("application env is:"+applicationEnv);


    }
}
