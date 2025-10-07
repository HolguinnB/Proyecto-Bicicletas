package com.edu.uptc.handlingBikes.GUI;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import com.edu.uptc.handlingBikes.enums.ETypeFile;
import com.edu.uptc.handlingBikes.persistence.HandlingPersistenceBike;
import com.edu.uptc.handlingBikes.persistence.HandlingPersistenceSale;
import com.edu.uptc.handlingBikes.persistence.HandlingPersistenceUser;
import com.edu.uptc.handlingBikes.model.Bike;
import com.edu.uptc.handlingBikes.model.Sale;

public class HandlingEventsMainWindow implements ActionListener {
    
    public static final String LOAD_BIKE_PLAIN = "LOAD_BIKE_PLAIN";
    public static final String LOAD_BIKE_CSV = "LOAD_BIKE_CSV";
    public static final String LOAD_BIKE_XML = "LOAD_BIKE_XML";
    public static final String LOAD_BIKE_JSON = "LOAD_BIKE_JSON";
    public static final String LOAD_BIKE_SERIALIZATE = "LOAD_BIKE_SERIALIZATE";
    public static final String LOAD_SALE_PLAIN = "LOAD_SALE_PLAIN";
    public static final String LOAD_SALE_CSV = "LOAD_SALE_CSV";
    public static final String LOAD_SALE_XML = "LOAD_SALE_XML";
    public static final String LOAD_SALE_JSON = "LOAD_SALE_JSON";
    public static final String LOAD_SALE_SERIALIZATE = "LOAD_SALE_SERIALIZATE";
    public static final String LOAD_USER_SERIALIZATE = "LOAD_USER_SERIALIZATE";
    
    public static final String ADD_BIKE = "ADD_BIKE";
    public static final String ADD_SALE = "ADD_SALE";
    public static final String ADD_USER_WINDOW = "ADD_USER_WINDOW";
    public static final String SEE_MORE_BIKE = "SEE_MORE_BIKE";
    public static final String SEE_MORE_SALE = "SEE_MORE_SALE";
    public static final String DELETE_BIKE = "DELETE_BIKE";
    public static final String DELETE_SALE = "DELETE_SALE";
    public static final String DELETE_USER = "DELETE_USER";
    public static final String SHOW_BIKES = "SHOW_BIKES";
    public static final String SHOW_SALES = "SHOW_SALES";
    public static final String SHOW_USERS = "SHOW_USERS";
    
    public static final String EXPORT_BIKE_FILE_PLAIN = "EXPORT_BIKE_FILE_PLAIN";
    public static final String EXPORT_SALE_FILE_PLAIN = "EXPORT_SALE_FILE_PLAIN";
    public static final String EXPORT_USER_SERIALIZATE = "EXPORT_USER_SERIALIZATE";
    public static final String EXPORT_BIKE_CSV = "EXPORT_BIKE_CSV";
    public static final String EXPORT_SALE_CSV = "EXPORT_SALE_CSV";
    public static final String EXPORT_BIKE_XML = "EXPORT_BIKE_XML";
    public static final String EXPORT_SALE_XML = "EXPORT_SALE_XML";
    public static final String EXPORT_BIKE_JSON = "EXPORT_BIKE_JSON";
    public static final String EXPORT_SALE_JSON = "EXPORT_SALE_JSON";
    public static final String EXPORT_BIKE_SERIALIZATE = "EXPORT_BIKE_SERIALIZATE";
    public static final String EXPORT_SALE_SERIALIZATE = "EXPORT_SALE_SERIALIZATE";
    
    public static final String SORT_TABLE = "SORT_TABLE";
    public static final String CLEAR_DUPLICATES = "CLEAR_DUPLICATES";
    
    private MainWindow mainWindow;
    
    public HandlingEventsMainWindow(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch(e.getActionCommand()) {
            case LOAD_BIKE_PLAIN:
                this.loadBikesTable(ETypeFile.FILE_PLAIN);
                break;
            case LOAD_BIKE_CSV:
                this.loadBikesTable(ETypeFile.CSV);
                break;
            case LOAD_BIKE_XML:
                this.loadBikesTable(ETypeFile.XML);
                break;
            case LOAD_BIKE_JSON:
                this.loadBikesTable(ETypeFile.JSON);
                break;
            case LOAD_BIKE_SERIALIZATE:
                this.loadBikesTable(ETypeFile.SER);
                break;
            case LOAD_SALE_PLAIN:
                this.loadSalesTable(ETypeFile.FILE_PLAIN);
                break;
            case LOAD_SALE_CSV:
                this.loadSalesTable(ETypeFile.CSV);
                break;
            case LOAD_SALE_XML:
                this.loadSalesTable(ETypeFile.XML);
                break;
            case LOAD_SALE_JSON:
                this.loadSalesTable(ETypeFile.JSON);
                break;
            case LOAD_SALE_SERIALIZATE:
                this.loadSalesTable(ETypeFile.SER);
                break;
            case LOAD_USER_SERIALIZATE:
                this.loadUsersTable(ETypeFile.SER);
                break;
            case SEE_MORE_BIKE:
                String code = HandlingPersistenceBike.CODE_BIKE_SELECTED;
                Bike bikeSeeMore = this.mainWindow.getHandlingPersistenceBike().findBikeByIndex(0, code);
                if(bikeSeeMore != null) {
                    StringBuilder content = new StringBuilder();
                    content.append("Código: " + bikeSeeMore.getCode() + "\n");
                    content.append("Marca: " + bikeSeeMore.getBrand() + "\n");
                    content.append("Color: " + bikeSeeMore.getColor() + "\n");
                    content.append("Tipo: " + bikeSeeMore.getType() + "\n");
                    content.append("Modelo: " + bikeSeeMore.getModel() + "\n");
                    content.append("Precio: $" + bikeSeeMore.getPrice() + "\n");
                    
                    java.util.List<Sale> bikeSales = this.mainWindow.getHandlingPersistenceSale().getSalesByBikeCode(code);
                    if(!bikeSales.isEmpty()) {
                        content.append("\n--- VENTAS RELACIONADAS ---\n");
                        for(Sale sale : bikeSales) {
                            content.append("• " + sale.getCustomerName() + " - Cantidad: " + sale.getQuantity() + " - Total: $" + sale.getTotalAmount() + "\n");
                        }
                    }
                    
                    JOptionPane.showMessageDialog(null, content.toString(), "Información Bicicleta", 
                            JOptionPane.DEFAULT_OPTION);
                }
                break;
            case SEE_MORE_SALE:
                String saleId = HandlingPersistenceSale.CODE_SALE_SELECTED;
                Sale saleSeeMore = this.mainWindow.getHandlingPersistenceSale().findSaleByIndex(0, saleId);
                if(saleSeeMore != null) {
                    StringBuilder content = new StringBuilder();
                    content.append("ID Venta: " + saleSeeMore.getId() + "\n");
                    content.append("Código Bicicleta: " + saleSeeMore.getBikeCode() + "\n");
                    content.append("Cliente: " + saleSeeMore.getCustomerName() + "\n");
                    content.append("Cantidad: " + saleSeeMore.getQuantity() + "\n");
                    content.append("Total: $" + saleSeeMore.getTotalAmount() + "\n");
                    content.append("Fecha: " + saleSeeMore.getSaleDate() + "\n");
                    
                    Bike relatedBike = this.mainWindow.getHandlingPersistenceBike().findBikeByCode(saleSeeMore.getBikeCode());
                    if(relatedBike != null) {
                        content.append("\n--- BICICLETA RELACIONADA ---\n");
                        content.append("Marca: " + relatedBike.getBrand() + "\n");
                        content.append("Modelo: " + relatedBike.getModel() + "\n");
                        content.append("Tipo: " + relatedBike.getType() + "\n");
                        content.append("Precio Unitario: $" + relatedBike.getPrice() + "\n");
                    } else {
                        content.append("\n--- BICICLETA RELACIONADA ---\n");
                        content.append("No se encontró la bicicleta con código: " + saleSeeMore.getBikeCode() + "\n");
                    }
                    
                    JOptionPane.showMessageDialog(null, content.toString(), "Información Venta", 
                            JOptionPane.DEFAULT_OPTION);
                }
                break;
            case ADD_BIKE:
                this.mainWindow.getAddBikeWindow().setVisible(true);
                break;
            case ADD_SALE:
                this.mainWindow.getAddSaleWindow().setVisible(true);
                break;
            case ADD_USER_WINDOW:
                this.mainWindow.getAddUserWindow().setVisible(true);
                break;
            case DELETE_BIKE:
                int option = JOptionPane.showConfirmDialog(null, 
                        "¿Estás seguro de que deseas eliminar la bicicleta?",
                        "Confirmación", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                if(option == JOptionPane.YES_OPTION) {
                    this.mainWindow.getHandlingPersistenceBike().deleteBike(
                            HandlingPersistenceBike.CODE_BIKE_SELECTED);
                    this.flushBikesData();
                    this.mainWindow.showBikes();
                }
                break;
            case DELETE_SALE:
                int optionSale = JOptionPane.showConfirmDialog(null, 
                        "¿Estás seguro de que deseas eliminar la venta?",
                        "Confirmación", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                if(optionSale == JOptionPane.YES_OPTION) {
                    this.mainWindow.getHandlingPersistenceSale().deleteSale(
                            HandlingPersistenceSale.CODE_SALE_SELECTED);
                    this.flushSalesData();
                    this.mainWindow.showSales();
                }
                break;
            case DELETE_USER:
                deleteUser();
                break;
            case SHOW_BIKES:
                this.mainWindow.showBikes();
                break;
            case SHOW_SALES:
                this.mainWindow.showSales();
                break;
            case SHOW_USERS:
                this.mainWindow.showUsers();
                break;
            case EXPORT_BIKE_FILE_PLAIN:
                exportFileWithFileChooser(ETypeFile.FILE_PLAIN, true, false);
                break;
            case EXPORT_SALE_FILE_PLAIN:
                exportFileWithFileChooser(ETypeFile.FILE_PLAIN, false, false);
                break;
            case EXPORT_USER_SERIALIZATE:
                exportFileWithFileChooser(ETypeFile.SER, false, true);
                break;
            case EXPORT_BIKE_CSV:
                exportFileWithFileChooser(ETypeFile.CSV, true, false);
                break;
            case EXPORT_SALE_CSV:
                exportFileWithFileChooser(ETypeFile.CSV, false, false);
                break;
            case EXPORT_BIKE_XML:
                exportFileWithFileChooser(ETypeFile.XML, true, false);
                break;
            case EXPORT_SALE_XML:
                exportFileWithFileChooser(ETypeFile.XML, false, false);
                break;
            case EXPORT_BIKE_JSON:
                exportFileWithFileChooser(ETypeFile.JSON, true, false);
                break;
            case EXPORT_SALE_JSON:
                exportFileWithFileChooser(ETypeFile.JSON, false, false);
                break;
            case EXPORT_BIKE_SERIALIZATE:
                exportFileWithFileChooser(ETypeFile.SER, true, false);
                break;
            case EXPORT_SALE_SERIALIZATE:
                exportFileWithFileChooser(ETypeFile.SER, false, false);
                break;
            case SORT_TABLE:
                sortTable();
                break;
            case CLEAR_DUPLICATES:
                clearDuplicates();
                break;
        }
    }
    
    private void flushBikesData() {
        this.mainWindow.getHandlingPersistenceBike().dumpFile(ETypeFile.FILE_PLAIN);
        this.mainWindow.getHandlingPersistenceBike().dumpFile(ETypeFile.CSV);
        this.mainWindow.getHandlingPersistenceBike().dumpFile(ETypeFile.XML);
        this.mainWindow.getHandlingPersistenceBike().dumpFile(ETypeFile.JSON);
        this.mainWindow.getHandlingPersistenceBike().dumpFile(ETypeFile.SER);
    }
    
    private void flushSalesData() {
        this.mainWindow.getHandlingPersistenceSale().dumpFile(ETypeFile.FILE_PLAIN);
        this.mainWindow.getHandlingPersistenceSale().dumpFile(ETypeFile.CSV);
        this.mainWindow.getHandlingPersistenceSale().dumpFile(ETypeFile.XML);
        this.mainWindow.getHandlingPersistenceSale().dumpFile(ETypeFile.JSON);
        this.mainWindow.getHandlingPersistenceSale().dumpFile(ETypeFile.SER);
    }
    
    private void loadBikesTable(ETypeFile eTypeFile) {
        this.mainWindow.getHandlingPersistenceBike().setListBikes(new ArrayList<>());
        this.mainWindow.getHandlingPersistenceBike().loadFile(eTypeFile);
        this.mainWindow.showBikes();
        JOptionPane.showMessageDialog(null, "Bicicletas cargadas exitosamente");
    }
    
    private void loadSalesTable(ETypeFile eTypeFile) {
        this.mainWindow.getHandlingPersistenceSale().setListSales(new ArrayList<>());
        this.mainWindow.getHandlingPersistenceSale().loadFile(eTypeFile);
        this.mainWindow.showSales();
        JOptionPane.showMessageDialog(null, "Ventas cargadas exitosamente");
    }
    
    private void loadUsersTable(ETypeFile eTypeFile) {
        this.mainWindow.getHandlingPersistenceUser().setListUsers(new ArrayList<>());
        this.mainWindow.getHandlingPersistenceUser().loadFile(eTypeFile);
        this.mainWindow.showUsers();
        JOptionPane.showMessageDialog(null, "Usuarios cargados exitosamente");
    }
    
    private void exportFile(ETypeFile fileType, boolean isBike, boolean isUser) {
        String extension = getFileExtension(fileType);
        
        if (isBike) {
            this.mainWindow.getHandlingPersistenceBike().dumpFile(fileType);
            JOptionPane.showMessageDialog(null, 
                    "Bicicletas exportadas exitosamente a " + extension.toUpperCase());
        } else if (isUser) {
            this.mainWindow.getHandlingPersistenceUser().dumpFile(fileType);
            JOptionPane.showMessageDialog(null, 
                    "Usuarios exportados exitosamente a " + extension.toUpperCase());
        } else {
            this.mainWindow.getHandlingPersistenceSale().dumpFile(fileType);
            JOptionPane.showMessageDialog(null, 
                    "Ventas exportadas exitosamente a " + extension.toUpperCase());
        }
    }
    
    private void exportFileWithFileChooser(ETypeFile fileType, boolean isBike, boolean isUser) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Guardar archivo de exportación");
        
        // Configurar filtro según el tipo de archivo
        String extension = getFileExtension(fileType);
        String description = getFileDescription(fileType);
        FileNameExtensionFilter filter = new FileNameExtensionFilter(description, extension);
        fileChooser.setFileFilter(filter);
        
        // Sugerir nombre de archivo por defecto
        String defaultFileName = getDefaultFileName(fileType, isBike, isUser);
        fileChooser.setSelectedFile(new java.io.File(defaultFileName));
        
        int userSelection = fileChooser.showSaveDialog(mainWindow);
        
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            java.io.File fileToSave = fileChooser.getSelectedFile();
            String filePath = fileToSave.getAbsolutePath();
            
            // Asegurar que tenga la extensión correcta
            if (!filePath.toLowerCase().endsWith("." + extension)) {
                filePath += "." + extension;
            }
            
            try {
                if (isBike) {
                    this.mainWindow.getHandlingPersistenceBike().exportFile(fileType, filePath);
                    JOptionPane.showMessageDialog(null, 
                            "Bicicletas exportadas exitosamente a:\n" + filePath);
                } else if (isUser) {
                    this.mainWindow.getHandlingPersistenceUser().exportFile(fileType, filePath);
                    JOptionPane.showMessageDialog(null, 
                            "Usuarios exportados exitosamente a:\n" + filePath);
                } else {
                    this.mainWindow.getHandlingPersistenceSale().exportFile(fileType, filePath);
                    JOptionPane.showMessageDialog(null, 
                            "Ventas exportadas exitosamente a:\n" + filePath);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, 
                        "Error al exportar el archivo: " + ex.getMessage(), 
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private String getDefaultFileName(ETypeFile fileType, boolean isBike, boolean isUser) {
        String prefix = "";
        if (isBike) {
            prefix = "bicicletas";
        } else if (isUser) {
            prefix = "usuarios";
        } else {
            prefix = "ventas";
        }
        
        String extension = getFileExtension(fileType);
        return prefix + "_exportado." + extension;
    }
    
    private String getFileDescription(ETypeFile fileType) {
        switch (fileType) {
            case FILE_PLAIN: return "Archivos de texto plano (*.txt)";
            case CSV: return "Archivos CSV (*.csv)";
            case XML: return "Archivos XML (*.xml)";
            case JSON: return "Archivos JSON (*.json)";
            case SER: return "Archivos serializados (*.ser)";
            default: return "Todos los archivos (*.*)";
        }
    }
    
    private void deleteUser() {
        int option = JOptionPane.showConfirmDialog(null, 
                "¿Estás seguro de que deseas eliminar el usuario?",
                "Confirmación", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if(option == JOptionPane.YES_OPTION) {
            boolean deleted = this.mainWindow.getHandlingPersistenceUser().deleteUser(
                    HandlingPersistenceUser.CODE_USER_SELECTED);
            if (deleted) {
                this.mainWindow.getHandlingPersistenceUser().dumpFile(ETypeFile.SER);
                JOptionPane.showMessageDialog(null, "Usuario eliminado exitosamente");
                this.mainWindow.showUsers();
            } else {
                JOptionPane.showMessageDialog(null, "Error al eliminar el usuario", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private String getFileExtension(ETypeFile fileType) {
        switch (fileType) {
            case FILE_PLAIN: return "txt";
            case CSV: return "csv";
            case XML: return "xml";
            case JSON: return "json";
            case SER: return "ser";
            default: return "txt";
        }
    }
    
    private void sortTable() {
        if (mainWindow.isShowingBikes()) {
            mainWindow.getHandlingPersistenceBike().sortBikesByBrand();
            mainWindow.showBikes();
            JOptionPane.showMessageDialog(null, "Bicicletas ordenadas por marca");
        } else {
            mainWindow.getHandlingPersistenceSale().sortSalesByTotalAmount();
            mainWindow.showSales();
            JOptionPane.showMessageDialog(null, "Ventas ordenadas por total");
        }
    }
    
    private void clearDuplicates() {
        int removedCount;
        if (mainWindow.isShowingBikes()) {
            removedCount = mainWindow.getHandlingPersistenceBike().removeDuplicateBikes();
            mainWindow.showBikes();
            JOptionPane.showMessageDialog(null, "Se eliminaron " + removedCount + " bicicletas duplicadas");
        } else {
            removedCount = mainWindow.getHandlingPersistenceSale().removeDuplicateSales();
            mainWindow.showSales();
            JOptionPane.showMessageDialog(null, "Se eliminaron " + removedCount + " ventas duplicadas");
        }
    }
}