package com.edu.uptc.handlingBikes.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Objects;
import java.util.Properties;

public class Config {
	
	private static Config config;
	
	private String pathFiles;
	
	private String nameFileTXT;
	
	private String nameFileCSV;
	
	private String nameFileJson;
	
	private String nameFileXML;
	
	private String nameFileSer;
	
	private String nameFileUserSer;
	
	private String nameFileSaleTXT;
	
    private String nameFileSaleCSV;
    
    private String nameFileSaleJson;
    
    private String nameFileSaleXML;
    
    private String nameFileSaleSer;
	
	private Properties properties;
	
	private Config() {
		this.properties= new Properties();
		try (FileInputStream entrada 
				= new FileInputStream("resources/config/appconfig.properties")) {
			properties.load(entrada);
            this.pathFiles = properties.getProperty("app.config.path.files");
            this.nameFileTXT =  properties.getProperty("app.config.path.file.name.txt");
            this.nameFileCSV = properties.getProperty("app.config.path.file.name.csv");
            this.nameFileJson = properties.getProperty("app.config.path.file.name.json");
            this.nameFileXML = properties.getProperty("app.config.path.file.name.xml");
            this.nameFileSer = properties.getProperty("app.config.path.file.name.ser");
            
            this.nameFileUserSer = properties.getProperty("app.config.path.file.name.user.ser");
            
            this.nameFileSaleTXT = properties.getProperty("app.config.path.file.name.sale.txt");
            this.nameFileSaleCSV = properties.getProperty("app.config.path.file.name.sale.csv");
            this.nameFileSaleJson = properties.getProperty("app.config.path.file.name.sale.json");
            this.nameFileSaleXML = properties.getProperty("app.config.path.file.name.sale.xml");
            this.nameFileSaleSer = properties.getProperty("app.config.path.file.name.sale.ser");

        } catch (IOException ex) {
            System.err.println("Error al cargar el archivo properties de configuración: " + ex.getMessage());
        }
	}
	
	public static Config getInstance() {
		if(Objects.isNull(config)) {
			config = new Config();
		}
		return config;
	}

	public String getPathFiles() {
		return pathFiles;
	}

	public void setPathFiles(String pathFiles) {
		this.pathFiles = pathFiles;
	}

	public String getNameFileTXT() {
		return nameFileTXT;
	}

	public void setNameFileTXT(String nameFileTXT) {
		this.nameFileTXT = nameFileTXT;
	}

	public String getNameFileCSV() {
		return nameFileCSV;
	}

	public void setNameFileCSV(String nameFileCSV) {
		this.nameFileCSV = nameFileCSV;
	}

	public String getNameFileJson() {
		return nameFileJson;
	}

	public void setNameFileJson(String nameFileJson) {
		this.nameFileJson = nameFileJson;
	}

	public String getNameFileXML() {
		return nameFileXML;
	}

	public void setNameFileXML(String nameFileXML) {
		this.nameFileXML = nameFileXML;
	}

	public String getNameFileSer() {
		return nameFileSer;
	}

	public void setNameFileSer(String nameFileSer) {
		this.nameFileSer = nameFileSer;
	}

	public String getNameFileUserSer() {
		return nameFileUserSer;
	}

	public void setNameFileUserSer(String nameFileUserSer) {
		this.nameFileUserSer = nameFileUserSer;
	}

	public String getNameFileSaleTXT() {
		return nameFileSaleTXT;
	}

	public void setNameFileSaleTXT(String nameFileSaleTXT) {
		this.nameFileSaleTXT = nameFileSaleTXT;
	}

	public String getNameFileSaleCSV() {
		return nameFileSaleCSV;
	}

	public void setNameFileSaleCSV(String nameFileSaleCSV) {
		this.nameFileSaleCSV = nameFileSaleCSV;
	}

	public String getNameFileSaleJson() {
		return nameFileSaleJson;
	}

	public void setNameFileSaleJson(String nameFileSaleJson) {
		this.nameFileSaleJson = nameFileSaleJson;
	}

	public String getNameFileSaleXML() {
		return nameFileSaleXML;
	}

	public void setNameFileSaleXML(String nameFileSaleXML) {
		this.nameFileSaleXML = nameFileSaleXML;
	}

	public String getNameFileSaleSer() {
		return nameFileSaleSer;
	}

	public void setNameFileSaleSer(String nameFileSaleSer) {
		this.nameFileSaleSer = nameFileSaleSer;
	}
}