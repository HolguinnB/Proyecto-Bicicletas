package com.edu.uptc.handlingBikes.GUI;

import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PanelSouthAddWindow extends JPanel{
    private static final long serialVersionUID = 1L;
    private JButton btnBack;
    private JButton btnAccept;
    private HandlingEventsAddWindow handlingEventsAddWindow;
    
    public PanelSouthAddWindow(MainWindow mainWindow, String type) {
        setLayout(new FlowLayout());
        this.setBorder(new EmptyBorder(0, 0, 50, 0));
        this.setBackground(Color.WHITE);
        
        this.btnBack = new JButton("Volver");
        this.btnBack.setIcon(new ImageIcon("resources/img/icons/back.png"));
        this.btnBack.setActionCommand(HandlingEventsAddWindow.GET_BACK);
        
        this.btnAccept = new JButton("Aceptar");
        this.btnAccept.setIcon(new ImageIcon("resources/img/icons/ok.png"));
        
        if (type.equals("bike")) {
            handlingEventsAddWindow = new HandlingEventsAddWindow(mainWindow, true);
            this.btnAccept.setActionCommand(HandlingEventsAddWindow.ADD_BIKE);
        } else if (type.equals("sale")) {
            handlingEventsAddWindow = new HandlingEventsAddWindow(mainWindow, false);
            this.btnAccept.setActionCommand(HandlingEventsAddWindow.ADD_SALE);
        } else if (type.equals("user")) {
            handlingEventsAddWindow = new HandlingEventsAddWindow(mainWindow, false);
            this.btnAccept.setActionCommand(HandlingEventsAddWindow.ADD_USER);
        }
        
        this.btnBack.addActionListener(handlingEventsAddWindow);
        this.btnAccept.addActionListener(handlingEventsAddWindow);
        
        this.add(btnBack);
        this.add(btnAccept);
    }
}