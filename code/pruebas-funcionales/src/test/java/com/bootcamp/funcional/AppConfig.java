package com.bootcamp.funcional;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public  class AppConfig {

    public static  String obtenerUrl() {
        Properties prop = new Properties();
        //Path ruta = Path.of("../../../../main/resources/config.properties");
        
      //  try (InputStream input = Files.newInputStream(ruta)){
      try (InputStream input = AppConfig.class.getResourceAsStream("/config.properties")){
            prop.load(input);
            System.out.println("URL Lab: "+prop.getProperty("lab.url"));
            return prop.getProperty("lab.url");
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    public static  String obtenerUser() {
        Properties prop = new Properties();
        //Path ruta = Path.of("../../../../main/resources/config.properties");
        
      //  try (InputStream input = Files.newInputStream(ruta)){
      try (InputStream input = AppConfig.class.getResourceAsStream("/config.properties")){
            prop.load(input);
            System.out.println("URL Lab: "+prop.getProperty("lab.user"));
            return prop.getProperty("lab.url");
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    public static  String obtenerPass() {
        Properties prop = new Properties();
        //Path ruta = Path.of("../../../../main/resources/config.properties");
        
      //  try (InputStream input = Files.newInputStream(ruta)){
      try (InputStream input = AppConfig.class.getResourceAsStream("/config.properties")){
            prop.load(input);
            System.out.println("URL Lab: "+prop.getProperty("lab.pass"));
            return prop.getProperty("lab.url");
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

}
