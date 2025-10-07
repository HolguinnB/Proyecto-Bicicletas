package com.edu.uptc.handlingBikes.GUI;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import com.edu.uptc.handlingBikes.enums.ETypeFile;

public class KeyboardShortcutsManager implements KeyListener {
    
    private MainWindow mainWindow;
    private boolean ctrlPressed = false;
    
    public KeyboardShortcutsManager(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_CONTROL) {
            ctrlPressed = true;
        }
        
        if (ctrlPressed) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_P:
                    handleCtrlP();
                    break;
                case KeyEvent.VK_J:
                    handleCtrlJ();
                    break;
                case KeyEvent.VK_X:
                    handleCtrlX();
                    break;
                case KeyEvent.VK_U:
                    handleCtrlU();
                    break;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_CONTROL) {
            ctrlPressed = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // No implementado
    }
    
    private void handleCtrlP() {
        mainWindow.addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_1) {
                    mainWindow.getHandlingPersistenceBike().loadFile(ETypeFile.FILE_PLAIN);
                    mainWindow.showBikes();
                    JOptionPane.showMessageDialog(mainWindow, "Bicicletas cargadas desde archivo plano");
                } else if (e.getKeyCode() == KeyEvent.VK_2) {
                    mainWindow.getHandlingPersistenceSale().loadFile(ETypeFile.FILE_PLAIN);
                    mainWindow.showSales();
                    JOptionPane.showMessageDialog(mainWindow, "Ventas cargadas desde archivo plano");
                }
                mainWindow.removeKeyListener(this);
            }
            
            @Override public void keyReleased(KeyEvent e) {}
            @Override public void keyTyped(KeyEvent e) {}
        });
    }
    
    private void handleCtrlJ() {
        mainWindow.addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_1) {
                    mainWindow.getHandlingPersistenceBike().loadFile(ETypeFile.JSON);
                    mainWindow.showBikes();
                    JOptionPane.showMessageDialog(mainWindow, "Bicicletas cargadas desde JSON");
                } else if (e.getKeyCode() == KeyEvent.VK_2) {
                    mainWindow.getHandlingPersistenceSale().loadFile(ETypeFile.JSON);
                    mainWindow.showSales();
                    JOptionPane.showMessageDialog(mainWindow, "Ventas cargadas desde JSON");
                }
                mainWindow.removeKeyListener(this);
            }
            
            @Override public void keyReleased(KeyEvent e) {}
            @Override public void keyTyped(KeyEvent e) {}
        });
    }
    
    private void handleCtrlX() {
        mainWindow.addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_1) {
                    mainWindow.getHandlingPersistenceBike().loadFile(ETypeFile.XML);
                    mainWindow.showBikes();
                    JOptionPane.showMessageDialog(mainWindow, "Bicicletas cargadas desde XML");
                } else if (e.getKeyCode() == KeyEvent.VK_2) {
                    mainWindow.getHandlingPersistenceSale().loadFile(ETypeFile.XML);
                    mainWindow.showSales();
                    JOptionPane.showMessageDialog(mainWindow, "Ventas cargadas desde XML");
                }
                mainWindow.removeKeyListener(this);
            }
            
            @Override public void keyReleased(KeyEvent e) {}
            @Override public void keyTyped(KeyEvent e) {}
        });
    }
    
    private void handleCtrlU() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Exportar a CSV");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Archivos CSV (*.csv)", "csv"));
        
        // Sugerir nombre de archivo por defecto
        String defaultFileName = "datos_exportados.csv";
        if (mainWindow.isShowingBikes()) {
            defaultFileName = "bicicletas_exportadas.csv";
        } else {
            defaultFileName = "ventas_exportadas.csv";
        }
        fileChooser.setSelectedFile(new java.io.File(defaultFileName));
        
        int userSelection = fileChooser.showSaveDialog(mainWindow);
        
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            java.io.File fileToSave = fileChooser.getSelectedFile();
            String filePath = fileToSave.getAbsolutePath();
            
            // Asegurar que tenga extensión .csv
            if (!filePath.toLowerCase().endsWith(".csv")) {
                filePath += ".csv";
            }
            
            try {
                if (mainWindow.isShowingBikes()) {
                    mainWindow.getHandlingPersistenceBike().exportFile(ETypeFile.CSV, filePath);
                } else {
                    mainWindow.getHandlingPersistenceSale().exportFile(ETypeFile.CSV, filePath);
                }
                JOptionPane.showMessageDialog(mainWindow, 
                        "Datos exportados a CSV exitosamente en:\n" + filePath);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(mainWindow, 
                        "Error al exportar el archivo: " + ex.getMessage(), 
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}