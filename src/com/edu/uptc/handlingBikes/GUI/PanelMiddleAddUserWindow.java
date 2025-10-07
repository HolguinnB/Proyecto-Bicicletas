package com.edu.uptc.handlingBikes.GUI;

import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PanelMiddleAddUserWindow extends JPanel {
    private static final long serialVersionUID = 1L;
    private JLabel lblUsername;
    private JLabel lblPassword;
    
    private StyledTextField inputUsername;
    private StyledTextField inputPassword;
    
    public PanelMiddleAddUserWindow() {
        this.setBackground(Color.WHITE);
        this.setBorder(new EmptyBorder(20, 35, 20, 35));
        setLayout(new GridLayout(4, 1));
        
        this.lblUsername = new JLabel("Usuario:");
        this.lblPassword = new JLabel("Contraseña:");
        
        this.inputUsername = new StyledTextField(false);
        this.inputPassword = new StyledTextField(true);
        
        this.add(this.lblUsername);
        this.add(this.inputUsername);
        this.add(this.lblPassword);
        this.add(this.inputPassword);
    }

    public StyledTextField getInputUsername() { return inputUsername; }
    public StyledTextField getInputPassword() { return inputPassword; }
}