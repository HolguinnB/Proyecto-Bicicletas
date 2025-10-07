package com.edu.uptc.handlingBikes.GUI;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import com.edu.uptc.handlingBikes.enums.ETypeFile;
import com.edu.uptc.handlingBikes.model.Bike;
import com.edu.uptc.handlingBikes.model.Sale;
import com.edu.uptc.handlingBikes.model.User;

public class HandlingEventsAddWindow implements ActionListener {
    
    private MainWindow mainWindow;
    private boolean isBike;
    
    public static final String GET_BACK = "GET_BACK";
    public static final String ADD_BIKE = "ADD_BIKE";
    public static final String ADD_SALE = "ADD_SALE";    
    public static final String ADD_USER = "ADD_USER";
    
    public HandlingEventsAddWindow(MainWindow mainWindow, boolean isBike) {
        this.mainWindow = mainWindow;
        this.isBike = isBike;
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
    
    private void flushUsersData() {
        this.mainWindow.getHandlingPersistenceUser().dumpFile(ETypeFile.SER);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        switch(e.getActionCommand()) {
            case GET_BACK:
                if(isBike) {
                    clearBikeFields();
                    this.mainWindow.getAddBikeWindow().setVisible(false);
                } else {
                    if (e.getSource() instanceof javax.swing.JButton) {
                        javax.swing.JButton source = (javax.swing.JButton) e.getSource();
                        if (source.getParent() instanceof PanelSouthAddWindow) {
                            PanelSouthAddWindow parent = (PanelSouthAddWindow) source.getParent();
                            if (this.mainWindow.getAddUserWindow() != null && 
                                this.mainWindow.getAddUserWindow().isVisible()) {
                                clearUserFields();
                                this.mainWindow.getAddUserWindow().setVisible(false);
                            } else {
                                clearSaleFields();
                                this.mainWindow.getAddSaleWindow().setVisible(false);
                            }
                        }
                    }
                }
                break;
            case ADD_BIKE:
                addBike();
                break;
            case ADD_SALE:
                addSale();
                break;
            case ADD_USER:
                addUser();
                break;
        }
    }
    
    private void clearBikeFields() {
        this.mainWindow.getAddBikeWindow().getPanelMiddleAddBikeWindow().getInputCode().setText("");
        this.mainWindow.getAddBikeWindow().getPanelMiddleAddBikeWindow().getInputBrand().setText("");
        this.mainWindow.getAddBikeWindow().getPanelMiddleAddBikeWindow().getInputColor().setText("");
        this.mainWindow.getAddBikeWindow().getPanelMiddleAddBikeWindow().getInputType().setText("");
        this.mainWindow.getAddBikeWindow().getPanelMiddleAddBikeWindow().getInputModel().setText("");
        this.mainWindow.getAddBikeWindow().getPanelMiddleAddBikeWindow().getInputPrice().setText("");
    }
    
    private void clearSaleFields() {
        this.mainWindow.getAddSaleWindow().getPanelMiddleAddSaleWindow().getInputId().setText("");
        this.mainWindow.getAddSaleWindow().getPanelMiddleAddSaleWindow().getInputBikeCode().setText("");
        this.mainWindow.getAddSaleWindow().getPanelMiddleAddSaleWindow().getInputCustomerName().setText("");
        this.mainWindow.getAddSaleWindow().getPanelMiddleAddSaleWindow().getInputQuantity().setText("");
        this.mainWindow.getAddSaleWindow().getPanelMiddleAddSaleWindow().getInputTotalAmount().setText("");
        this.mainWindow.getAddSaleWindow().getPanelMiddleAddSaleWindow().getInputSaleDate().setText("");
    }
    
    private void clearUserFields() {
        if (this.mainWindow.getAddUserWindow() != null) {
            this.mainWindow.getAddUserWindow().getPanelMiddleAddUserWindow().getInputUsername().setText("");
            this.mainWindow.getAddUserWindow().getPanelMiddleAddUserWindow().getInputPassword().setText("");
        }
    }
    
    private void addBike() {
        try {
            String code = this.mainWindow.getAddBikeWindow().getPanelMiddleAddBikeWindow().getInputCode().getText();
            String brand = this.mainWindow.getAddBikeWindow().getPanelMiddleAddBikeWindow().getInputBrand().getText();
            String color = this.mainWindow.getAddBikeWindow().getPanelMiddleAddBikeWindow().getInputColor().getText();
            String type = this.mainWindow.getAddBikeWindow().getPanelMiddleAddBikeWindow().getInputType().getText();
            String model = this.mainWindow.getAddBikeWindow().getPanelMiddleAddBikeWindow().getInputModel().getText();
            String price = this.mainWindow.getAddBikeWindow().getPanelMiddleAddBikeWindow().getInputPrice().getText();
            
            Bike bike = new Bike(code, brand, color, type, model, price);
            
            if(this.mainWindow.getHandlingPersistenceBike().addBike(bike)) {
                this.flushBikesData();
                this.mainWindow.getAddBikeWindow().setVisible(false);
                JOptionPane.showMessageDialog(null, "Bicicleta creada exitosamente");
                this.mainWindow.showBikes();
            } else {
                JOptionPane.showMessageDialog(null, "Error: Código de bicicleta ya existe", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void addSale() {
        try {
            String id = this.mainWindow.getAddSaleWindow().getPanelMiddleAddSaleWindow().getInputId().getText();
            String bikeCode = this.mainWindow.getAddSaleWindow().getPanelMiddleAddSaleWindow().getInputBikeCode().getText();
            String customerName = this.mainWindow.getAddSaleWindow().getPanelMiddleAddSaleWindow().getInputCustomerName().getText();
            int quantity = Integer.parseInt(this.mainWindow.getAddSaleWindow().getPanelMiddleAddSaleWindow().getInputQuantity().getText());
            String totalAmount = this.mainWindow.getAddSaleWindow().getPanelMiddleAddSaleWindow().getInputTotalAmount().getText();
            LocalDate saleDate = LocalDate.parse(this.mainWindow.getAddSaleWindow().getPanelMiddleAddSaleWindow().getInputSaleDate().getText());
            
            if (quantity < 1) {
                JOptionPane.showMessageDialog(null, "Error: La cantidad debe ser mayor a 0", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Sale sale = new Sale(id, bikeCode, customerName, quantity, totalAmount, saleDate);
            
            if(this.mainWindow.getHandlingPersistenceSale().addSale(sale)) {
                this.flushSalesData();
                this.mainWindow.getAddSaleWindow().setVisible(false);
                JOptionPane.showMessageDialog(null, "Venta creada exitosamente");
                this.mainWindow.showSales();
            } else {
                JOptionPane.showMessageDialog(null, "Error: ID de venta ya existe", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Error: La cantidad debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void addUser() {
        try {
            String username = this.mainWindow.getAddUserWindow().getPanelMiddleAddUserWindow().getInputUsername().getText();
            String password = new String(this.mainWindow.getAddUserWindow().getPanelMiddleAddUserWindow().getInputPassword().getPassword());
            
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Error: Usuario y contraseña son campos obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if(this.mainWindow.getHandlingPersistenceUser().addUser(username, password)) {
                this.flushUsersData();
                this.mainWindow.getAddUserWindow().setVisible(false);
                JOptionPane.showMessageDialog(null, "Usuario creado exitosamente");
            } else {
                JOptionPane.showMessageDialog(null, "Error: El usuario ya existe", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}