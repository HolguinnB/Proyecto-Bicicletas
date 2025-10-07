package com.edu.uptc.handlingBikes.GUI;

import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PanelMiddleAddSaleWindow extends JPanel {
    private static final long serialVersionUID = 1L;
    private JLabel lblId;
    private JLabel lblBikeCode;
    private JLabel lblCustomerName;
    private JLabel lblQuantity;
    private JLabel lblTotalAmount;
    private JLabel lblSaleDate;
    
    private StyledTextField inputId;
    private StyledTextField inputBikeCode;
    private StyledTextField inputCustomerName;
    private StyledTextField inputQuantity;
    private StyledTextField inputTotalAmount;
    private StyledTextField inputSaleDate;
    
    public PanelMiddleAddSaleWindow() {
        this.setBackground(Color.WHITE);
        this.setBorder(new EmptyBorder(10, 35, 10, 35));
        setLayout(new GridLayout(14, 1));
        
        this.lblId = new JLabel("ID Venta");
        this.lblBikeCode = new JLabel("Código Bicicleta");
        this.lblCustomerName = new JLabel("Cliente");
        this.lblQuantity = new JLabel("Cantidad");
        this.lblTotalAmount = new JLabel("Total");
        this.lblSaleDate = new JLabel("Fecha (YYYY-MM-DD)");
        
        this.inputId = new StyledTextField(Boolean.FALSE);
        this.inputBikeCode = new StyledTextField(Boolean.FALSE);
        this.inputCustomerName = new StyledTextField(Boolean.FALSE);
        this.inputQuantity = new StyledTextField(Boolean.FALSE);
        this.inputTotalAmount = new StyledTextField(Boolean.FALSE);
        this.inputSaleDate = new StyledTextField(Boolean.FALSE);
        
        this.add(this.lblId);
        this.add(this.inputId);
        this.add(this.lblBikeCode);
        this.add(this.inputBikeCode);
        this.add(this.lblCustomerName);
        this.add(this.inputCustomerName);
        this.add(this.lblQuantity);
        this.add(this.inputQuantity);
        this.add(this.lblTotalAmount);
        this.add(this.inputTotalAmount);
        this.add(this.lblSaleDate);
        this.add(this.inputSaleDate);
    }

    public StyledTextField getInputId() { return inputId; }
    public StyledTextField getInputBikeCode() { return inputBikeCode; }
    public StyledTextField getInputCustomerName() { return inputCustomerName; }
    public StyledTextField getInputQuantity() { return inputQuantity; }
    public StyledTextField getInputTotalAmount() { return inputTotalAmount; }
    public StyledTextField getInputSaleDate() { return inputSaleDate; }
}