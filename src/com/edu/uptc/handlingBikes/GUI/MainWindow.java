package com.edu.uptc.handlingBikes.GUI;

import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JFrame;
import com.edu.uptc.handlingBikes.enums.ETypeFile;
import com.edu.uptc.handlingBikes.persistence.HandlingPersistenceBike;
import com.edu.uptc.handlingBikes.persistence.HandlingPersistenceSale;
import com.edu.uptc.handlingBikes.persistence.HandlingPersistenceUser;

public class MainWindow extends JFrame {
    private static final long serialVersionUID = 1L;
    private OptionsBar optionBar;
    private PanelNorthMainWindow panelNorthMainWindow;
    private PanelMiddleMainWindow panelMiddleMainWindow;
    private PanelBottomMainWindow panelBottomMainWindow;
    private PanelRightMainWindow panelRightMainWindow;
    
    private AddBikeWindow addBikeWindow;
    private AddSaleWindow addSaleWindow;
    private AddUserWindow addUserWindow;
    
    private HandlingEventsMainWindow handlingEventsMainWindow;
    private HandlingPersistenceBike handlingPersistenceBike;
    private HandlingPersistenceSale handlingPersistenceSale;
    private HandlingPersistenceUser handlingPersistenceUser;
    
    private boolean showingBikes = true;
    
    public MainWindow() {
        setSize(1024, 690);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBackground(Color.WHITE);
        setTitle("Sistema de Gestión de Bicicletas y Ventas");
        
        this.handlingEventsMainWindow = new HandlingEventsMainWindow(this);
        this.handlingPersistenceBike = new HandlingPersistenceBike();
        this.handlingPersistenceSale = new HandlingPersistenceSale();
        this.handlingPersistenceUser = new HandlingPersistenceUser();
        
        this.optionBar = new OptionsBar(this);
        this.panelNorthMainWindow = new PanelNorthMainWindow(this);
        this.panelMiddleMainWindow = new PanelMiddleMainWindow(this);
        this.panelBottomMainWindow = new PanelBottomMainWindow(this);
        this.panelRightMainWindow = new PanelRightMainWindow(this);
        this.panelRightMainWindow.setVisible(false);
        
        this.addBikeWindow = new AddBikeWindow(this);
        this.addSaleWindow = new AddSaleWindow(this);
        this.addUserWindow = new AddUserWindow(this);
        
        this.setJMenuBar(optionBar);
        this.add(panelNorthMainWindow, BorderLayout.NORTH);
        this.add(this.panelMiddleMainWindow, BorderLayout.CENTER);
        this.add(panelBottomMainWindow, BorderLayout.SOUTH);
        this.add(panelRightMainWindow, BorderLayout.EAST);
        
        KeyboardShortcutsManager shortcutsManager = new KeyboardShortcutsManager(this);
        this.addKeyListener(shortcutsManager);
        this.setFocusable(true);
        
        this.showBikes();
    }
    
    public void showBikes() {
        this.showingBikes = true;
        this.panelNorthMainWindow.getLblTitleMainWindow().setText("ADMINISTRACIÓN DE BICICLETAS");
        this.panelMiddleMainWindow.setDefaultTableModel(new String[]{"Código", "Marca", "Color", "Tipo", "Modelo", "Precio"});
        this.panelRightMainWindow.updateButtons(true);
        loadBikesTable();
        this.panelRightMainWindow.setVisible(false);
    }
    
    public void showSales() {
        this.showingBikes = false;
        this.panelNorthMainWindow.getLblTitleMainWindow().setText("ADMINISTRACIÓN DE VENTAS");
        this.panelMiddleMainWindow.setDefaultTableModel(new String[]{"ID", "Código Bici", "Cliente", "Cantidad", "Total", "Fecha"});
        this.panelRightMainWindow.updateButtons(false);
        loadSalesTable();
        this.panelRightMainWindow.setVisible(false);
    }
    
    public void showUsers() {
        this.showingBikes = false;
        this.panelNorthMainWindow.getLblTitleMainWindow().setText("ADMINISTRACIÓN DE USUARIOS");
        this.panelMiddleMainWindow.setDefaultTableModel(new String[]{"Usuario", "Contraseña"});
        this.panelRightMainWindow.updateButtons(false);
        loadUsersTable();
        this.panelRightMainWindow.setVisible(false);
    }
    
    private void loadBikesTable() {
        this.clearTable();
        this.handlingPersistenceBike.getListBikes().forEach(bike -> {
            Object[] row = new Object[] {
                bike.getCode(), 
                bike.getBrand(), 
                bike.getColor(), 
                bike.getType(), 
                bike.getModel(), 
                bike.getPrice()
            };
            this.panelMiddleMainWindow.addRow(row);
        });
    }
    
    private void loadSalesTable() {
        this.clearTable();
        this.handlingPersistenceSale.getListSales().forEach(sale -> {
            Object[] row = new Object[] {
                sale.getId(), 
                sale.getBikeCode(), 
                sale.getCustomerName(), 
                sale.getQuantity(), 
                sale.getTotalAmount(),
                sale.getSaleDate()
            };
            this.panelMiddleMainWindow.addRow(row);
        });
    }
    
    private void loadUsersTable() {
        this.clearTable();
        this.handlingPersistenceUser.getListUsers().forEach(user -> {
            Object[] row = new Object[] {
                user.getUsername(), 
                "••••••••"
            };
            this.panelMiddleMainWindow.addRow(row);
        });
    }
    
    private void clearTable(){
        for(int i = (this.panelMiddleMainWindow.getDtm().getRowCount() - 1) ; i >= 0 ; i--){    
            this.panelMiddleMainWindow.getDtm().removeRow(i);
        }    
    }
    
    public boolean isShowingBikes() { return showingBikes; }
    public HandlingPersistenceBike getHandlingPersistenceBike() { return handlingPersistenceBike; }
    public HandlingPersistenceSale getHandlingPersistenceSale() { return handlingPersistenceSale; }
    public HandlingPersistenceUser getHandlingPersistenceUser() { return handlingPersistenceUser; }
    public OptionsBar getOptionBar() { return optionBar; }
    public PanelNorthMainWindow getPanelNorthMainWindow() { return panelNorthMainWindow; }
    public PanelMiddleMainWindow getPanelMiddleMainWindow() { return panelMiddleMainWindow; }
    public PanelBottomMainWindow getPanelBottomMainWindow() { return panelBottomMainWindow; }
    public PanelRightMainWindow getPanelRightMainWindow() { return panelRightMainWindow; }
    public AddBikeWindow getAddBikeWindow() { return addBikeWindow; }
    public AddSaleWindow getAddSaleWindow() { return addSaleWindow; }
    public AddUserWindow getAddUserWindow() { return addUserWindow; }
    public HandlingEventsMainWindow getHandlingEventsMainWindow() { return handlingEventsMainWindow; }

    public static void main(String[] args) {
        MainWindow main = new MainWindow();
        main.setVisible(true);
    }
}