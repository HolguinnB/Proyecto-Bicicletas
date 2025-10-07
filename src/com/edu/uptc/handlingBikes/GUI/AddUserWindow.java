package com.edu.uptc.handlingBikes.GUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class AddUserWindow extends JFrame {
    private static final long serialVersionUID = 1L;
    private JLabel lblTitle;
    private PanelMiddleAddUserWindow panelMiddleAddUserWindow;
    private PanelSouthAddWindow panelSouthAddWindow;

    public AddUserWindow(MainWindow mainWindow) {
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        
        this.panelMiddleAddUserWindow = new PanelMiddleAddUserWindow();
        this.panelSouthAddWindow = new PanelSouthAddWindow(mainWindow, "user");
        
        JPanel panelNorth = new JPanel();
        this.lblTitle = new JLabel("Agregar Usuario");
        Font fontAux = lblTitle.getFont();
        Font fontTitle = new Font(fontAux.getName(), Font.BOLD, 24);
        this.lblTitle.setFont(fontTitle);
        panelNorth.setBorder(new EmptyBorder(15, 0, 15, 0));
        panelNorth.add(this.lblTitle);
        panelNorth.setBackground(Color.WHITE);
        
        this.add(panelNorth, BorderLayout.NORTH);
        this.add(this.panelMiddleAddUserWindow, BorderLayout.CENTER);
        this.add(panelSouthAddWindow, BorderLayout.SOUTH);
    }

    public PanelMiddleAddUserWindow getPanelMiddleAddUserWindow() {
        return panelMiddleAddUserWindow;
    }
}