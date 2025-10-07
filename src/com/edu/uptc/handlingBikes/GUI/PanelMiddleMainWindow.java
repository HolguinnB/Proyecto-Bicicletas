package com.edu.uptc.handlingBikes.GUI;

import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import com.edu.uptc.handlingBikes.persistence.HandlingPersistenceBike;
import com.edu.uptc.handlingBikes.persistence.HandlingPersistenceSale;
import com.edu.uptc.handlingBikes.persistence.HandlingPersistenceUser;

public class PanelMiddleMainWindow extends JPanel {
    private static final long serialVersionUID = 1L;
    
    private DefaultTableModel dtm;
    private JTable table;
    private MainWindow mainWindow;
    
    public PanelMiddleMainWindow(MainWindow mainWindow) {
        setLayout(new GridLayout(1, 1));
        setBorder(new EmptyBorder(40, 10, 10, 10));
        setBackground(Color.WHITE);
        this.mainWindow = mainWindow;
        this.buildComponents();
        this.addComponents();
    }
    
    private void buildComponents() {
        String[] titles = {"Código", "Marca", "Color", "Tipo", "Modelo", "Precio"};
        dtm = new DefaultTableModel(titles, 0);
        table = new JTable(dtm);
        table.setBackground(Color.WHITE);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        this.table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                     int fila = table.getSelectedRow();
                     
                     if (mainWindow.isShowingBikes()) {
                         String code = table.getValueAt(fila, 0).toString();
                         HandlingPersistenceBike.CODE_BIKE_SELECTED = code;
                     } else {
                         String title = mainWindow.getPanelNorthMainWindow().getLblTitleMainWindow().getText();
                         if (title.contains("USUARIOS")) {
                             String username = table.getValueAt(fila, 0).toString();
                             HandlingPersistenceUser.CODE_USER_SELECTED = username;
                         } else {
                             String id = table.getValueAt(fila, 0).toString();
                             HandlingPersistenceSale.CODE_SALE_SELECTED = id;
                         }
                     }
                     mainWindow.getPanelRightMainWindow().setVisible(true);
                }
            }
        });
    }
    
    public void setDefaultTableModel(String[] titles) {
        dtm = new DefaultTableModel(titles, 0);
        this.table.setModel(dtm);
        
        this.table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                     int fila = table.getSelectedRow();
                     
                     if (mainWindow.isShowingBikes()) {
                         String code = table.getValueAt(fila, 0).toString();
                         HandlingPersistenceBike.CODE_BIKE_SELECTED = code;
                     } else {
                         String title = mainWindow.getPanelNorthMainWindow().getLblTitleMainWindow().getText();
                         if (title.contains("USUARIOS")) {
                             String username = table.getValueAt(fila, 0).toString();
                             HandlingPersistenceUser.CODE_USER_SELECTED = username;
                         } else {
                             String id = table.getValueAt(fila, 0).toString();
                             HandlingPersistenceSale.CODE_SALE_SELECTED = id;
                         }
                     }
                     mainWindow.getPanelRightMainWindow().setVisible(true);
                }
            }
        });
        
        dtm.setRowCount(0);
    }
    
    private void addComponents() {
        this.add(new JScrollPane(table));    
    }
    
    public void addRow(Object[] row) {
        dtm.addRow(row);
    }

    public DefaultTableModel getDtm() { return dtm; }
    public void setDtm(DefaultTableModel dtm) { this.dtm = dtm; }
    public JTable getTable() { return table; }
    public void setTable(JTable table) { this.table = table; }
}