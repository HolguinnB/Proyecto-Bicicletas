package com.edu.uptc.handlingBikes.GUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class AddBikeWindow extends JFrame {
    private static final long serialVersionUID = 1L;
    private JLabel lblTitle;
    private PanelMiddleAddBikeWindow panelMiddleAddBikeWindow;
    private PanelSouthAddWindow panelSouthAddWindow;

    public AddBikeWindow(MainWindow mainWindow) {
        setSize(600, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        
        this.panelMiddleAddBikeWindow = new PanelMiddleAddBikeWindow();
        this.panelSouthAddWindow = new PanelSouthAddWindow(mainWindow, "bike");
        
        JPanel panelNorth = new JPanel();
        this.lblTitle = new JLabel("Agregar Bicicleta");
        Font fontAux = lblTitle.getFont();
        Font fontTitle = new Font(fontAux.getName(), Font.BOLD, 24);
        this.lblTitle.setFont(fontTitle);
        panelNorth.setBorder(new EmptyBorder(15, 0, 15, 0));
        panelNorth.add(this.lblTitle);
        panelNorth.setBackground(Color.WHITE);
        
        this.add(panelNorth, BorderLayout.NORTH);
        this.add(this.panelMiddleAddBikeWindow, BorderLayout.CENTER);
        this.add(panelSouthAddWindow, BorderLayout.SOUTH);
    }

    public PanelMiddleAddBikeWindow getPanelMiddleAddBikeWindow() {
        return panelMiddleAddBikeWindow;
    }
}