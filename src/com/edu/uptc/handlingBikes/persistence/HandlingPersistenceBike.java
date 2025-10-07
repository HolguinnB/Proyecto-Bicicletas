package com.edu.uptc.handlingBikes.persistence;

import java.io.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.stream.Collectors;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

import com.edu.uptc.handlingBikes.config.Config;
import com.edu.uptc.handlingBikes.constants.CommonConstants;
import com.edu.uptc.handlingBikes.enums.ETypeFile;
import com.edu.uptc.handlingBikes.interfaces.IActionsFile;
import com.edu.uptc.handlingBikes.model.Bike;

public class HandlingPersistenceBike extends FilePlain implements IActionsFile {

    public static String CODE_BIKE_SELECTED = "";
    private List<Bike> listBikes;
    private Config config;

    public HandlingPersistenceBike() {
        this.listBikes = new ArrayList<>();
        this.config = Config.getInstance();
    }

    public Boolean addBike(Bike bike) {
        if (Objects.isNull(this.findBikeByCode(bike.getCode()))) {
            this.listBikes.add(bike);
            return true;
        }
        return false;
    }

    public Bike findBikeByIndex(int index, String value) {
        switch (index) {
            case 0: // Code
                for (Bike bike : this.listBikes) {
                    if (bike.getCode().equals(value)) {
                        return bike;
                    }
                }
                break;
            case 1: // Brand
                for (Bike bike : this.listBikes) {
                    if (bike.getBrand().equals(value)) {
                        return bike;
                    }
                }
                break;
            case 2: // Color
                for (Bike bike : this.listBikes) {
                    if (bike.getColor().equals(value)) {
                        return bike;
                    }
                }
                break;
            case 3: // Type
                for (Bike bike : this.listBikes) {
                    if (bike.getType().equals(value)) {
                        return bike;
                    }
                }
                break;
            case 4: // Model
                for (Bike bike : this.listBikes) {
                    if (bike.getModel().equals(value)) {
                        return bike;
                    }
                }
                break;
            case 5: // Price
                for (Bike bike : this.listBikes) {
                    if (bike.getPrice().equals(value)) {
                        return bike;
                    }
                }
                break;
        }
        return null;
    }

    public Bike findBikeByCode(String code) {
        for (Bike bike : this.listBikes) {
            if (bike.getCode().equals(code)) {
                return bike;
            }
        }
        return null;
    }

    public Boolean deleteBike(String code) {
        int index = -1;
        for (int i = 0; i < this.listBikes.size(); i++) {
            if (this.listBikes.get(i).getCode().equals(code)) {
                index = i;
            }
        }
        if (index == -1) {
            return false;
        }
        this.listBikes.remove(index);
        return true;
    }

    @Override
    public void loadFile(ETypeFile eTypeFile) {
    	this.listBikes.clear();
    	
        if (eTypeFile.equals(ETypeFile.FILE_PLAIN)) {
            String nameFile = config.getNameFileTXT();
            loadFilePlain(nameFile);
        }
        if (eTypeFile.equals(ETypeFile.CSV)) {
            String nameFile = config.getNameFileCSV();
            loadFilePlain(nameFile);
        }
        if (eTypeFile.equals(ETypeFile.JSON)) {
            this.loadFileJSON();
        }
        if (eTypeFile.equals(ETypeFile.XML)) {
            this.loadFileXML();
        }
        if (eTypeFile.equals(ETypeFile.SER)) {
            this.loadFileSerializate();
        }
    }

    private void loadFileXML() {
    	this.listBikes.clear();
        try {
            File file = new File(config.getPathFiles().concat(config.getNameFileXML()));
            DocumentBuilderFactory builderFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = builderFactory.newDocumentBuilder();
            Document document = documentBuilder.parse(file);
            NodeList list = document.getElementsByTagName("bike");
            for (int i = 0; i < list.getLength(); i++) {
                String code = document.getElementsByTagName("code").item(i).getTextContent();
                String brand = document.getElementsByTagName("brand").item(i).getTextContent();
                String color = document.getElementsByTagName("color").item(i).getTextContent();
                String type = document.getElementsByTagName("type").item(i).getTextContent();
                String model = document.getElementsByTagName("model").item(i).getTextContent();
                String price = document.getElementsByTagName("price").item(i).getTextContent();
                
                this.listBikes.add(new Bike(code, brand, color, type, model, price));
            }
        } catch (Exception e) {
            System.out.println("Se presentó un error en el cargue del archivo XML: " + e.getMessage());
        }
    }

    private void loadFileJSON() {
    	
    	this.listBikes.clear();
    	
        List<String> contentInLine = this.reader(
                config.getPathFiles().concat(config.getNameFileJson()))
                .stream().filter(line -> !line.equals("[") && !line.equals("]") &&
                        !line.equals(CommonConstants.BREAK_LINE) &&
                        !line.trim().isEmpty() && !line.trim().isBlank())
                .collect(Collectors.toList());
        for (String line : contentInLine) {
            line = line.replace("{", "").replace("},", "").replace("}", "");
            StringTokenizer tokens = new StringTokenizer(line, ",");
            while (tokens.hasMoreElements()) {
                String code = this.escapeValue(tokens.nextToken().split(":")[1]);
                String brand = this.escapeValue(tokens.nextToken().split(":")[1]);
                String color = this.escapeValue(tokens.nextToken().split(":")[1]);
                String type = this.escapeValue(tokens.nextToken().split(":")[1]);
                String model = this.escapeValue(tokens.nextToken().split(":")[1]);
                String price = this.escapeValue(tokens.nextToken().split(":")[1]);
                this.listBikes.add(new Bike(code, brand, color, type, model, price));
            }
        }
    }

    private String escapeValue(String value) {
        return value.replace("\"", "").trim();
    }

    @Override
    public void dumpFile(ETypeFile eTypeFile) {
        if (eTypeFile.equals(ETypeFile.FILE_PLAIN)) {
            String nameFile = config.getNameFileTXT();
            dumpFilePlain(nameFile, null);
        }
        if (eTypeFile.equals(ETypeFile.CSV)) {
            String nameFile = config.getNameFileCSV();
            dumpFilePlain(nameFile, null);
        }
        if (eTypeFile.equals(ETypeFile.JSON)) {
            dumpFileJSON();
        }
        if (eTypeFile.equals(ETypeFile.XML)) {
            dumpFileXML();
        }
        if (eTypeFile.equals(ETypeFile.SER)) {
            this.dumpFileSerializate();
        }
    }

    public void exportFile(ETypeFile eTypeFile, String fullPath) {
        if (eTypeFile.equals(ETypeFile.FILE_PLAIN)) {
            dumpFilePlain(null, fullPath);
        }
        if (eTypeFile.equals(ETypeFile.CSV)) {
            dumpFilePlain(null, fullPath);
        }
        if (eTypeFile.equals(ETypeFile.JSON)) {
            dumpFileJSON(fullPath);
        }
        if (eTypeFile.equals(ETypeFile.XML)) {
            dumpFileXML(fullPath);
        }
        if (eTypeFile.equals(ETypeFile.SER)) {
            this.dumpFileSerializate(fullPath);
        }
    }

    private void dumpFileXML() {
        dumpFileXML(config.getPathFiles().concat(config.getNameFileXML()));
    }

    private void dumpFileXML(String fullPath) {
        List<String> records = new ArrayList<>();
        records.add("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        records.add("<bikes>");
        for (Bike bike : this.listBikes) {
            records.add("  <bike>");
            records.add("    <code>" + bike.getCode() + "</code>");
            records.add("    <brand>" + escapeXML(bike.getBrand()) + "</brand>");
            records.add("    <color>" + escapeXML(bike.getColor()) + "</color>");
            records.add("    <type>" + escapeXML(bike.getType()) + "</type>");
            records.add("    <model>" + escapeXML(bike.getModel()) + "</model>");
            records.add("    <price>" + bike.getPrice() + "</price>");
            records.add("  </bike>");
        }
        records.add("</bikes>");
        this.writer(fullPath, records);
    }

    private String escapeXML(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;")
                   .replace("'", "&apos;");
    }

    private void dumpFileJSON() {
        dumpFileJSON(config.getPathFiles().concat(config.getNameFileJson()));
    }

    private void dumpFileJSON(String fullPath) {
        StringBuilder json = null;
        List<String> content = new ArrayList<String>();
        content.add("[");
        int contador = 0;
        int total = listBikes.size();
        for (Bike bike : this.listBikes) {
            json = new StringBuilder();
            json.append("  {");
            json.append("  \"code\":\"").append(escape(bike.getCode())).append("\",");
            json.append("  \"brand\":\"").append(escape(bike.getBrand())).append("\",");
            json.append("  \"color\":\"").append(escape(bike.getColor())).append("\",");
            json.append("  \"type\":\"").append(escape(bike.getType())).append("\",");
            json.append("  \"model\":\"").append(escape(bike.getModel())).append("\",");
            json.append("  \"price\":\"").append(escape(bike.getPrice())).append("\"");
            json.append("  }");

            contador++;
            if (contador < total) {
                json.append(",");
            }
            content.add(json.toString());
        }
        content.add("]");
        this.writer(fullPath, content);
    }

    private String escape(String value) {
        if (value == null) return "";
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private void loadFilePlain(String nameFile) {
    	this.listBikes.clear();
    	
        List<String> contentInLine = this.reader(
                config.getPathFiles().concat(nameFile));
        contentInLine.forEach(row -> {
            StringTokenizer tokens = new StringTokenizer(
                    row, CommonConstants.SEMICOLON);
            while (tokens.hasMoreElements()) {
                String code = tokens.nextToken();
                String brand = tokens.nextToken();
                String color = tokens.nextToken();
                String type = tokens.nextToken();
                String model = tokens.nextToken();
                String price = tokens.nextToken();
                this.listBikes.add(
                        new Bike(code, brand, color, type, model, price));
            }
        });
    }

    private void dumpFilePlain(String nameFile, String fullPath) {
        StringBuilder rutaArchivo = new StringBuilder();
        if (fullPath != null) {
            rutaArchivo.append(fullPath);
        } else {
            rutaArchivo.append(config.getPathFiles());
            rutaArchivo.append(nameFile);
        }

        List<String> records = new ArrayList<>();
        for (Bike bike : this.listBikes) {
            StringBuilder contentBike = new StringBuilder();
            contentBike.append(bike.getCode()).append(CommonConstants.SEMICOLON);
            contentBike.append(bike.getBrand()).append(CommonConstants.SEMICOLON);
            contentBike.append(bike.getColor()).append(CommonConstants.SEMICOLON);
            contentBike.append(bike.getType()).append(CommonConstants.SEMICOLON);
            contentBike.append(bike.getModel()).append(CommonConstants.SEMICOLON);
            contentBike.append(bike.getPrice());
            records.add(contentBike.toString());
        }
        this.writer(rutaArchivo.toString(), records);
    }

    private void dumpFileSerializate() {
        dumpFileSerializate(config.getPathFiles().concat(config.getNameFileSer()));
    }

    private void dumpFileSerializate(String fullPath) {
        try (FileOutputStream fileOut = new FileOutputStream(fullPath);
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
            out.writeObject(this.listBikes);
        } catch (IOException i) {
            i.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private void loadFileSerializate() {
    	this.listBikes.clear();
    	
        try (FileInputStream fileIn = new FileInputStream(
                this.config.getPathFiles().concat(this.config.getNameFileSer()));
             ObjectInputStream in = new ObjectInputStream(fileIn)) {
            this.listBikes = (List<Bike>) in.readObject();
        } catch (IOException i) {
            i.printStackTrace();
        } catch (ClassNotFoundException c) {
            c.printStackTrace();
        }
    }

    public void sortBikesByBrand() {
        this.listBikes.sort((b1, b2) -> b1.getBrand().compareToIgnoreCase(b2.getBrand()));
        this.dumpAllFormats();
    }

    public int removeDuplicateBikes() {
        Set<String> seenCodes = new HashSet<>();
        List<Bike> uniqueBikes = new ArrayList<>();
        int removedCount = 0;
        
        for (Bike bike : this.listBikes) {
            if (!seenCodes.contains(bike.getCode())) {
                seenCodes.add(bike.getCode());
                uniqueBikes.add(bike);
            } else {
                removedCount++;
            }
        }
        
        this.listBikes = uniqueBikes;
        this.dumpAllFormats();
        return removedCount;
    }

    private void dumpAllFormats() {
        this.dumpFile(ETypeFile.FILE_PLAIN);
        this.dumpFile(ETypeFile.CSV);
        this.dumpFile(ETypeFile.XML);
        this.dumpFile(ETypeFile.JSON);
        this.dumpFile(ETypeFile.SER);
    }

    public List<Bike> getListBikes() {
        return listBikes;
    }

    public void setListBikes(List<Bike> listBikes) {
        this.listBikes = listBikes;
    }
}