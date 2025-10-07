package com.edu.uptc.handlingBikes.GUI;


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class AddSaleWindow extends JFrame {
    private static final long serialVersionUID = 1L;
    private JLabel lblTitle;
    private PanelMiddleAddSaleWindow panelMiddleAddSaleWindow;
    private PanelSouthAddWindow panelSouthAddWindow;

    public AddSaleWindow(MainWindow mainWindow) {
        setSize(600, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        
        this.panelMiddleAddSaleWindow = new PanelMiddleAddSaleWindow();
        this.panelSouthAddWindow = new PanelSouthAddWindow(mainWindow, "sale");
        
        JPanel panelNorth = new JPanel();
        this.lblTitle = new JLabel("Agregar Venta");
        Font fontAux = lblTitle.getFont();
        Font fontTitle = new Font(fontAux.getName(), Font.BOLD, 24);
        this.lblTitle.setFont(fontTitle);
        panelNorth.setBorder(new EmptyBorder(15, 0, 15, 0));
        panelNorth.add(this.lblTitle);
        panelNorth.setBackground(Color.WHITE);
        
        this.add(panelNorth, BorderLayout.NORTH);
        this.add(this.panelMiddleAddSaleWindow, BorderLayout.CENTER);
        this.add(panelSouthAddWindow, BorderLayout.SOUTH);
    }

    public PanelMiddleAddSaleWindow getPanelMiddleAddSaleWindow() {
        return panelMiddleAddSaleWindow;
    }
}