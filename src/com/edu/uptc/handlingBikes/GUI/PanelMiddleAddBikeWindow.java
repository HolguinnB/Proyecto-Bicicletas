package com.edu.uptc.handlingBikes.GUI;

import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PanelMiddleAddBikeWindow extends JPanel {
    private static final long serialVersionUID = 1L;
    private JLabel lblCode;
    private JLabel lblBrand;
    private JLabel lblColor;
    private JLabel lblType;
    private JLabel lblModel;
    private JLabel lblPrice;
    
    private StyledTextField inputCode;
    private StyledTextField inputBrand;
    private StyledTextField inputColor;
    private StyledTextField inputType;
    private StyledTextField inputModel;
    private StyledTextField inputPrice;
    
    public PanelMiddleAddBikeWindow() {
        this.setBackground(Color.WHITE);
        this.setBorder(new EmptyBorder(10, 35, 10, 35));
        setLayout(new GridLayout(14, 1));
        
        this.lblCode = new JLabel("Código");
        this.lblBrand = new JLabel("Marca");
        this.lblColor = new JLabel("Color");
        this.lblType = new JLabel("Tipo");
        this.lblModel = new JLabel("Modelo");
        this.lblPrice = new JLabel("Precio");
        
        this.inputCode = new StyledTextField(Boolean.FALSE);
        this.inputBrand = new StyledTextField(Boolean.FALSE);
        this.inputColor = new StyledTextField(Boolean.FALSE);
        this.inputType = new StyledTextField(Boolean.FALSE);
        this.inputModel = new StyledTextField(Boolean.FALSE);
        this.inputPrice = new StyledTextField(Boolean.FALSE);
        
        this.add(this.lblCode);
        this.add(this.inputCode);
        this.add(this.lblBrand);
        this.add(this.inputBrand);
        this.add(this.lblColor);
        this.add(this.inputColor);
        this.add(this.lblType);
        this.add(this.inputType);
        this.add(this.lblModel);
        this.add(this.inputModel);
        this.add(this.lblPrice);
        this.add(this.inputPrice);
    }

    public StyledTextField getInputCode() { return inputCode; }
    public StyledTextField getInputBrand() { return inputBrand; }
    public StyledTextField getInputColor() { return inputColor; }
    public StyledTextField getInputType() { return inputType; }
    public StyledTextField getInputModel() { return inputModel; }
    public StyledTextField getInputPrice() { return inputPrice; }
}