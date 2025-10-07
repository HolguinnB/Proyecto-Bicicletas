package com.edu.uptc.handlingBikes.GUI;

import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

public class OptionsBar extends JMenuBar{
    private static final long serialVersionUID = 1L;
    
    private JMenu optMenuBikes;
    private JMenu optMenuSales;
    private JMenu optMenuUsers;
    private JMenu optImport;
    private JMenu optExport;
    
    private JMenuItem optCreateBike;
    private JMenuItem optCreateSale;
    private JMenuItem optCreateUser;
    private JMenuItem optShowBikes;
    private JMenuItem optShowSales;
    private JMenuItem optShowUsers;
    
    private JMenuItem optImportBikePlain;
    private JMenuItem optImportBikeCSV;
    private JMenuItem optImportBikeXML;
    private JMenuItem optImportBikeJSON;
    private JMenuItem optImportBikeSer;
    
    private JMenuItem optImportSalePlain;
    private JMenuItem optImportSaleCSV;
    private JMenuItem optImportSaleXML;
    private JMenuItem optImportSaleJSON;
    private JMenuItem optImportSaleSer;
    
    private JMenuItem optImportUserSer;
    
    private JMenuItem optExportBikePlain;
    private JMenuItem optExportBikeCSV;
    private JMenuItem optExportBikeXML;
    private JMenuItem optExportBikeJSON;
    private JMenuItem optExportBikeSer;
    
    private JMenuItem optExportSalePlain;
    private JMenuItem optExportSaleCSV;
    private JMenuItem optExportSaleXML;
    private JMenuItem optExportSaleJSON;
    private JMenuItem optExportSaleSer;
    
    private JMenuItem optExportUserSer;
    
    private MainWindow mainWindow;
    
    public OptionsBar(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.setBackground(Color.WHITE);
        
        this.optMenuBikes = new JMenu("Bicicletas");
        this.optMenuSales = new JMenu("Ventas");
        this.optMenuUsers = new JMenu("Usuarios");
        this.optImport = new JMenu("Importar");
        this.optExport = new JMenu("Exportar");
        
        // Opciones de Bicicletas
        this.optCreateBike = new JMenuItem("Agregar Bicicleta");
        this.optCreateBike.setActionCommand(HandlingEventsMainWindow.ADD_BIKE);
        this.optCreateBike.addActionListener(this.mainWindow.getHandlingEventsMainWindow());
        
        this.optShowBikes = new JMenuItem("Ver Bicicletas");
        this.optShowBikes.setActionCommand(HandlingEventsMainWindow.SHOW_BIKES);
        this.optShowBikes.addActionListener(this.mainWindow.getHandlingEventsMainWindow());
        
        // Opciones de Ventas
        this.optCreateSale = new JMenuItem("Agregar Venta");
        this.optCreateSale.setActionCommand(HandlingEventsMainWindow.ADD_SALE);
        this.optCreateSale.addActionListener(this.mainWindow.getHandlingEventsMainWindow());
        
        this.optShowSales = new JMenuItem("Ver Ventas");
        this.optShowSales.setActionCommand(HandlingEventsMainWindow.SHOW_SALES);
        this.optShowSales.addActionListener(this.mainWindow.getHandlingEventsMainWindow());
        
        // Opciones de Usuarios
        this.optCreateUser = new JMenuItem("Agregar Usuario");
        this.optCreateUser.setActionCommand(HandlingEventsMainWindow.ADD_USER_WINDOW);
        this.optCreateUser.addActionListener(this.mainWindow.getHandlingEventsMainWindow());
        
        this.optShowUsers = new JMenuItem("Ver Usuarios");
        this.optShowUsers.setActionCommand(HandlingEventsMainWindow.SHOW_USERS);
        this.optShowUsers.addActionListener(this.mainWindow.getHandlingEventsMainWindow());
        
        // Importar Bicicletas
        this.optImportBikePlain = new JMenuItem("Bicicletas - Plano");
        this.optImportBikePlain.setActionCommand(HandlingEventsMainWindow.LOAD_BIKE_PLAIN);
        this.optImportBikePlain.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.optImportBikeCSV = new JMenuItem("Bicicletas - CSV");
        this.optImportBikeCSV.setActionCommand(HandlingEventsMainWindow.LOAD_BIKE_CSV);
        this.optImportBikeCSV.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.optImportBikeXML = new JMenuItem("Bicicletas - XML");
        this.optImportBikeXML.setActionCommand(HandlingEventsMainWindow.LOAD_BIKE_XML);
        this.optImportBikeXML.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.optImportBikeJSON = new JMenuItem("Bicicletas - JSON");
        this.optImportBikeJSON.setActionCommand(HandlingEventsMainWindow.LOAD_BIKE_JSON);
        this.optImportBikeJSON.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.optImportBikeSer = new JMenuItem("Bicicletas - Serializado");
        this.optImportBikeSer.setActionCommand(HandlingEventsMainWindow.LOAD_BIKE_SERIALIZATE);
        this.optImportBikeSer.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        // Importar Ventas
        this.optImportSalePlain = new JMenuItem("Ventas - Plano");
        this.optImportSalePlain.setActionCommand(HandlingEventsMainWindow.LOAD_SALE_PLAIN);
        this.optImportSalePlain.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.optImportSaleCSV = new JMenuItem("Ventas - CSV");
        this.optImportSaleCSV.setActionCommand(HandlingEventsMainWindow.LOAD_SALE_CSV);
        this.optImportSaleCSV.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.optImportSaleXML = new JMenuItem("Ventas - XML");
        this.optImportSaleXML.setActionCommand(HandlingEventsMainWindow.LOAD_SALE_XML);
        this.optImportSaleXML.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.optImportSaleJSON = new JMenuItem("Ventas - JSON");
        this.optImportSaleJSON.setActionCommand(HandlingEventsMainWindow.LOAD_SALE_JSON);
        this.optImportSaleJSON.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.optImportSaleSer = new JMenuItem("Ventas - Serializado");
        this.optImportSaleSer.setActionCommand(HandlingEventsMainWindow.LOAD_SALE_SERIALIZATE);
        this.optImportSaleSer.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        // Importar Usuarios
        this.optImportUserSer = new JMenuItem("Usuarios - Serializado");
        this.optImportUserSer.setActionCommand(HandlingEventsMainWindow.LOAD_USER_SERIALIZATE);
        this.optImportUserSer.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        // Exportar Bicicletas
        this.optExportBikePlain = new JMenuItem("Bicicletas - Plano");
        this.optExportBikePlain.setActionCommand(HandlingEventsMainWindow.EXPORT_BIKE_FILE_PLAIN);
        this.optExportBikePlain.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.optExportBikeCSV = new JMenuItem("Bicicletas - CSV");
        this.optExportBikeCSV.setActionCommand(HandlingEventsMainWindow.EXPORT_BIKE_CSV);
        this.optExportBikeCSV.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.optExportBikeXML = new JMenuItem("Bicicletas - XML");
        this.optExportBikeXML.setActionCommand(HandlingEventsMainWindow.EXPORT_BIKE_XML);
        this.optExportBikeXML.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.optExportBikeJSON = new JMenuItem("Bicicletas - JSON");
        this.optExportBikeJSON.setActionCommand(HandlingEventsMainWindow.EXPORT_BIKE_JSON);
        this.optExportBikeJSON.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.optExportBikeSer = new JMenuItem("Bicicletas - Serializado");
        this.optExportBikeSer.setActionCommand(HandlingEventsMainWindow.EXPORT_BIKE_SERIALIZATE);
        this.optExportBikeSer.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        // Exportar Ventas
        this.optExportSalePlain = new JMenuItem("Ventas - Plano");
        this.optExportSalePlain.setActionCommand(HandlingEventsMainWindow.EXPORT_SALE_FILE_PLAIN);
        this.optExportSalePlain.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.optExportSaleCSV = new JMenuItem("Ventas - CSV");
        this.optExportSaleCSV.setActionCommand(HandlingEventsMainWindow.EXPORT_SALE_CSV);
        this.optExportSaleCSV.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.optExportSaleXML = new JMenuItem("Ventas - XML");
        this.optExportSaleXML.setActionCommand(HandlingEventsMainWindow.EXPORT_SALE_XML);
        this.optExportSaleXML.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.optExportSaleJSON = new JMenuItem("Ventas - JSON");
        this.optExportSaleJSON.setActionCommand(HandlingEventsMainWindow.EXPORT_SALE_JSON);
        this.optExportSaleJSON.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.optExportSaleSer = new JMenuItem("Ventas - Serializado");
        this.optExportSaleSer.setActionCommand(HandlingEventsMainWindow.EXPORT_SALE_SERIALIZATE);
        this.optExportSaleSer.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        // Exportar Usuarios
        this.optExportUserSer = new JMenuItem("Usuarios - Serializado");
        this.optExportUserSer.setActionCommand(HandlingEventsMainWindow.EXPORT_USER_SERIALIZATE);
        this.optExportUserSer.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        // Construir menú de Bicicletas
        this.optMenuBikes.add(this.optCreateBike);
        this.optMenuBikes.add(this.optShowBikes);
        
        // Construir menú de Ventas
        this.optMenuSales.add(this.optCreateSale);
        this.optMenuSales.add(this.optShowSales);
        
        // Construir menú de Usuarios
        this.optMenuUsers.add(this.optCreateUser);
        this.optMenuUsers.add(this.optShowUsers);
        
        // Construir menú de Importar
        JMenu importBikes = new JMenu("Bicicletas");
        importBikes.add(optImportBikePlain);
        importBikes.add(optImportBikeCSV);
        importBikes.add(optImportBikeXML);
        importBikes.add(optImportBikeJSON);
        importBikes.add(optImportBikeSer);
        
        JMenu importSales = new JMenu("Ventas");
        importSales.add(optImportSalePlain);
        importSales.add(optImportSaleCSV);
        importSales.add(optImportSaleXML);
        importSales.add(optImportSaleJSON);
        importSales.add(optImportSaleSer);
        
        JMenu importUsers = new JMenu("Usuarios");
        importUsers.add(optImportUserSer);
        
        this.optImport.add(importBikes);
        this.optImport.add(importSales);
        this.optImport.add(importUsers);
        
        // Construir menú de Exportar
        JMenu exportBikes = new JMenu("Bicicletas");
        exportBikes.add(optExportBikePlain);
        exportBikes.add(optExportBikeCSV);
        exportBikes.add(optExportBikeXML);
        exportBikes.add(optExportBikeJSON);
        exportBikes.add(optExportBikeSer);
        
        JMenu exportSales = new JMenu("Ventas");
        exportSales.add(optExportSalePlain);
        exportSales.add(optExportSaleCSV);
        exportSales.add(optExportSaleXML);
        exportSales.add(optExportSaleJSON);
        exportSales.add(optExportSaleSer);
        
        JMenu exportUsers = new JMenu("Usuarios");
        exportUsers.add(optExportUserSer);
        
        this.optExport.add(exportBikes);
        this.optExport.add(exportSales);
        this.optExport.add(exportUsers);
        
        // Agregar todos los menús a la barra
        this.add(optMenuBikes);
        this.add(optMenuSales);
        this.add(optMenuUsers);
        this.add(optImport);
        this.add(optExport);
    }
}