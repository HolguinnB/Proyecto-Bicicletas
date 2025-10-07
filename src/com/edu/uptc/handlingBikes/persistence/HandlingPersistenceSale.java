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
import com.edu.uptc.handlingBikes.model.Sale;

public class HandlingPersistenceSale extends FilePlain implements IActionsFile {

    public static String CODE_SALE_SELECTED = "";
    private List<Sale> listSales;
    private Config config;

    public HandlingPersistenceSale() {
        this.listSales = new ArrayList<>();
        this.config = Config.getInstance();
    }

    public Boolean addSale(Sale sale) {
        if (Objects.isNull(this.findSaleById(sale.getId()))) {
            this.listSales.add(sale);
            return true;
        }
        return false;
    }

    public Boolean updateSale(Sale newSale) {
        Sale actualSale = null;
        int index = -1;
        for (int i = 0; i < this.listSales.size(); i++) {
            if (this.listSales.get(i).getId().equals(newSale.getId())) {
                actualSale = this.listSales.get(i);
                index = i;
            }
        }
        if (index == -1) {
            return false;
        }
        actualSale.setBikeCode(newSale.getBikeCode());
        actualSale.setCustomerName(newSale.getCustomerName());
        actualSale.setQuantity(newSale.getQuantity());
        actualSale.setTotalAmount(newSale.getTotalAmount());
        actualSale.setSaleDate(newSale.getSaleDate());
        this.listSales.set(index, actualSale);
        return true;
    }

    public Sale findSaleByIndex(int index, String value) {
        switch (index) {
            case 0: // ID
                for (Sale sale : this.listSales) {
                    if (sale.getId().equals(value)) {
                        return sale;
                    }
                }
                break;
            case 1: // Bike Code
                for (Sale sale : this.listSales) {
                    if (sale.getBikeCode().equals(value)) {
                        return sale;
                    }
                }
                break;
            case 2: // Customer Name
                for (Sale sale : this.listSales) {
                    if (sale.getCustomerName().equals(value)) {
                        return sale;
                    }
                }
                break;
            case 3: // Quantity
                for (Sale sale : this.listSales) {
                    if (String.valueOf(sale.getQuantity()).equals(value)) {
                        return sale;
                    }
                }
                break;
            case 4: // Total Amount
                for (Sale sale : this.listSales) {
                    if (sale.getTotalAmount().equals(value)) {
                        return sale;
                    }
                }
                break;
            case 5: // Sale Date
                for (Sale sale : this.listSales) {
                    if (sale.getSaleDate().toString().equals(value)) {
                        return sale;
                    }
                }
                break;
        }
        return null;
    }

    public Sale findSaleById(String id) {
        for (Sale sale : this.listSales) {
            if (sale.getId().equals(id)) {
                return sale;
            }
        }
        return null;
    }

    public List<Sale> getSalesByBikeCode(String bikeCode) {
        List<Sale> sales = new ArrayList<>();
        for (Sale sale : this.listSales) {
            if (sale.getBikeCode().equals(bikeCode)) {
                sales.add(sale);
            }
        }
        return sales;
    }

    public Boolean deleteSale(String id) {
        int index = -1;
        for (int i = 0; i < this.listSales.size(); i++) {
            if (this.listSales.get(i).getId().equals(id)) {
                index = i;
            }
        }
        if (index == -1) {
            return false;
        }
        this.listSales.remove(index);
        return true;
    }

    @Override
    public void loadFile(ETypeFile eTypeFile) {
        if (eTypeFile.equals(ETypeFile.FILE_PLAIN)) {
            String nameFile = config.getNameFileSaleTXT();
            loadFilePlain(nameFile);
        }
        if (eTypeFile.equals(ETypeFile.CSV)) {
            String nameFile = config.getNameFileSaleCSV();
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
        try {
            File file = new File(config.getPathFiles().concat(config.getNameFileSaleXML()));
            DocumentBuilderFactory builderFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = builderFactory.newDocumentBuilder();
            Document document = documentBuilder.parse(file);
            NodeList list = document.getElementsByTagName("sale");
            for (int i = 0; i < list.getLength(); i++) {
                String id = document.getElementsByTagName("id").item(i).getTextContent();
                String bikeCode = document.getElementsByTagName("bikeCode").item(i).getTextContent();
                String customerName = document.getElementsByTagName("customerName").item(i).getTextContent();
                int quantity = Integer.parseInt(document.getElementsByTagName("quantity").item(i).getTextContent());
                String totalAmount = document.getElementsByTagName("totalAmount").item(i).getTextContent();
                String saleDate = document.getElementsByTagName("saleDate").item(i).getTextContent();
                
                this.listSales.add(new Sale(id, bikeCode, customerName, quantity, totalAmount, java.time.LocalDate.parse(saleDate)));
            }
        } catch (Exception e) {
            System.out.println("Se presentó un error en el cargue del archivo XML: " + e.getMessage());
        }
    }

    private void loadFileJSON() {
    List<String> contentInLine = this.reader(
        config.getPathFiles().concat(config.getNameFileSaleJson()))
                .stream().filter(line -> !line.equals("[") && !line.equals("]") &&
                        !line.equals(CommonConstants.BREAK_LINE) &&
                        !line.trim().isEmpty() && !line.trim().isBlank())
                .collect(Collectors.toList());
        for (String line : contentInLine) {
            line = line.replace("{", "").replace("},", "").replace("}", "");
            StringTokenizer tokens = new StringTokenizer(line, ",");
            while (tokens.hasMoreElements()) {
                String id = this.escapeValue(tokens.nextToken().split(":")[1]);
                String bikeCode = this.escapeValue(tokens.nextToken().split(":")[1]);
                String customerName = this.escapeValue(tokens.nextToken().split(":")[1]);
                int quantity = Integer.parseInt(this.escapeValue(tokens.nextToken().split(":")[1]));
                String totalAmount = this.escapeValue(tokens.nextToken().split(":")[1]);
                String saleDate = this.escapeValue(tokens.nextToken().split(":")[1]);
                this.listSales.add(new Sale(id, bikeCode, customerName, quantity, totalAmount, java.time.LocalDate.parse(saleDate)));
            }
        }
    }

    private String escapeValue(String value) {
        return value.replace("\"", "").trim();
    }

    @Override
    public void dumpFile(ETypeFile eTypeFile) {
        if (eTypeFile.equals(ETypeFile.FILE_PLAIN)) {
            String nameFile = config.getNameFileSaleTXT();
            dumpFilePlain(nameFile, null);
        }
        if (eTypeFile.equals(ETypeFile.CSV)) {
            String nameFile = config.getNameFileSaleCSV();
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
    dumpFileXML(config.getPathFiles().concat(config.getNameFileSaleXML()));
    }

    private void dumpFileXML(String fullPath) {
        List<String> records = new ArrayList<>();
        records.add("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        records.add("<sales>");
        for (Sale sale : this.listSales) {
            records.add("  <sale>");
            records.add("    <id>" + sale.getId() + "</id>");
            records.add("    <bikeCode>" + escapeXML(sale.getBikeCode()) + "</bikeCode>");
            records.add("    <customerName>" + escapeXML(sale.getCustomerName()) + "</customerName>");
            records.add("    <quantity>" + sale.getQuantity() + "</quantity>");
            records.add("    <totalAmount>" + sale.getTotalAmount() + "</totalAmount>");
            records.add("    <saleDate>" + sale.getSaleDate() + "</saleDate>");
            records.add("  </sale>");
        }
        records.add("</sales>");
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
    dumpFileJSON(config.getPathFiles().concat(config.getNameFileSaleJson()));
    }

    private void dumpFileJSON(String fullPath) {
        StringBuilder json = null;
        List<String> content = new ArrayList<String>();
        content.add("[");
        int contador = 0;
        int total = listSales.size();
        for (Sale sale : this.listSales) {
            json = new StringBuilder();
            json.append("  {");
            json.append("  \"id\":\"").append(escape(sale.getId())).append("\",");
            json.append("  \"bikeCode\":\"").append(escape(sale.getBikeCode())).append("\",");
            json.append("  \"customerName\":\"").append(escape(sale.getCustomerName())).append("\",");
            json.append("  \"quantity\":").append(sale.getQuantity()).append(",");
            json.append("  \"totalAmount\":\"").append(escape(sale.getTotalAmount())).append("\",");
            json.append("  \"saleDate\":\"").append(sale.getSaleDate()).append("\"");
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
        List<String> contentInLine = this.reader(
                config.getPathFiles().concat(nameFile));
        contentInLine.forEach(row -> {
            StringTokenizer tokens = new StringTokenizer(
                    row, CommonConstants.SEMICOLON);
            while (tokens.hasMoreElements()) {
                String id = tokens.nextToken();
                String bikeCode = tokens.nextToken();
                String customerName = tokens.nextToken();
                int quantity = Integer.parseInt(tokens.nextToken());
                String totalAmount = tokens.nextToken();
                String saleDate = tokens.nextToken();
                this.listSales.add(
                        new Sale(id, bikeCode, customerName, quantity, totalAmount, java.time.LocalDate.parse(saleDate)));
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
        for (Sale sale : this.listSales) {
            StringBuilder contentSale = new StringBuilder();
            contentSale.append(sale.getId()).append(CommonConstants.SEMICOLON);
            contentSale.append(sale.getBikeCode()).append(CommonConstants.SEMICOLON);
            contentSale.append(sale.getCustomerName()).append(CommonConstants.SEMICOLON);
            contentSale.append(sale.getQuantity()).append(CommonConstants.SEMICOLON);
            contentSale.append(sale.getTotalAmount()).append(CommonConstants.SEMICOLON);
            contentSale.append(sale.getSaleDate());
            records.add(contentSale.toString());
        }
        this.writer(rutaArchivo.toString(), records);
    }

    private void dumpFileSerializate() {
    dumpFileSerializate(config.getPathFiles().concat(config.getNameFileSaleSer()));
    }

    private void dumpFileSerializate(String fullPath) {
        try (FileOutputStream fileOut = new FileOutputStream(fullPath);
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
            out.writeObject(this.listSales);
        } catch (IOException i) {
            i.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private void loadFileSerializate() {
        try (FileInputStream fileIn = new FileInputStream(
                this.config.getPathFiles().concat(this.config.getNameFileSaleSer()));
             ObjectInputStream in = new ObjectInputStream(fileIn)) {
            this.listSales = (List<Sale>) in.readObject();
        } catch (IOException i) {
            i.printStackTrace();
        } catch (ClassNotFoundException c) {
            c.printStackTrace();
        }
    }

    public void sortSalesByTotalAmount() {
        this.listSales.sort((s1, s2) -> Double.compare(Double.parseDouble(s2.getTotalAmount()), Double.parseDouble(s1.getTotalAmount())));
        this.dumpAllFormats();
    }

    public int removeDuplicateSales() {
        Set<String> seenIds = new HashSet<>();
        List<Sale> uniqueSales = new ArrayList<>();
        int removedCount = 0;
        
        for (Sale sale : this.listSales) {
            if (!seenIds.contains(sale.getId())) {
                seenIds.add(sale.getId());
                uniqueSales.add(sale);
            } else {
                removedCount++;
            }
        }
        
        this.listSales = uniqueSales;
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

    public List<Sale> getListSales() {
        return listSales;
    }

    public void setListSales(List<Sale> listSales) {
        this.listSales = listSales;
    }
}