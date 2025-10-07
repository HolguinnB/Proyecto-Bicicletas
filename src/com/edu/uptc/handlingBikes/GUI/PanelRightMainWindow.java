package com.edu.uptc.handlingBikes.GUI;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PanelRightMainWindow extends JPanel{
    private static final long serialVersionUID = 1L;
    private JButton btnSeeMore;
    private JButton btnDelete;
    private MainWindow mainWindow;
    
    public PanelRightMainWindow(MainWindow mainWindow) {
        setBorder(new EmptyBorder(200, 15, 0, 15));
        setLayout(new GridLayout(10, 1));
        this.mainWindow = mainWindow;
        
        this.btnSeeMore = new JButton("Ver más");
        this.btnDelete = new JButton("Eliminar");
        
        updateButtons(true);
        
        this.add(btnSeeMore);
        this.add(btnDelete);
    }
    
    public void updateButtons(boolean isBike) {
        for (java.awt.event.ActionListener al : btnSeeMore.getActionListeners()) {
            btnSeeMore.removeActionListener(al);
        }
        for (java.awt.event.ActionListener al : btnDelete.getActionListeners()) {
            btnDelete.removeActionListener(al);
        }
        
        if (isBike) {
            btnSeeMore.setActionCommand(HandlingEventsMainWindow.SEE_MORE_BIKE);
            btnDelete.setActionCommand(HandlingEventsMainWindow.DELETE_BIKE);
        } else {
            String title = mainWindow.getPanelNorthMainWindow().getLblTitleMainWindow().getText();
            if (title.contains("USUARIOS")) {
                btnSeeMore.setActionCommand(HandlingEventsMainWindow.SEE_MORE_SALE);
                btnDelete.setActionCommand(HandlingEventsMainWindow.DELETE_USER);
            } else {
                btnSeeMore.setActionCommand(HandlingEventsMainWindow.SEE_MORE_SALE);
                btnDelete.setActionCommand(HandlingEventsMainWindow.DELETE_SALE);
            }
        }
        
        btnSeeMore.addActionListener(mainWindow.getHandlingEventsMainWindow());
        btnDelete.addActionListener(mainWindow.getHandlingEventsMainWindow());
    }

    public JButton getBtnSeeMore() { return btnSeeMore; }
    public JButton getBtnDelete() { return btnDelete; }
}