/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

public class vistaConversor extends javax.swing.JFrame {
    

   
    public vistaConversor() {
        initComponents();
         setTitle("Conversor de Temperatura"); 
        setLocationRelativeTo(null);
        txtResultado.setEditable(false); 
         cmbConversion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {
        "Celsius a Fahrenheit", "Fahrenheit a Celsius"
    }));
    }
    

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblEntrada = new javax.swing.JLabel();
        lblResultado = new javax.swing.JLabel();
        txtEntrada = new javax.swing.JTextField();
        txtResultado = new javax.swing.JTextField();
        cmbConversion = new javax.swing.JComboBox<>();
        btnConvertir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblEntrada.setText("Entrada");
        getContentPane().add(lblEntrada, new org.netbeans.lib.awtextra.AbsoluteConstraints(174, 102, 55, -1));

        lblResultado.setText("Resultado");
        getContentPane().add(lblResultado, new org.netbeans.lib.awtextra.AbsoluteConstraints(174, 146, 55, -1));
        getContentPane().add(txtEntrada, new org.netbeans.lib.awtextra.AbsoluteConstraints(247, 99, 71, -1));
        getContentPane().add(txtResultado, new org.netbeans.lib.awtextra.AbsoluteConstraints(247, 143, 71, -1));

        cmbConversion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Celsius a Fahrenheit ", "Fahrenheit a Celsius" }));
        getContentPane().add(cmbConversion, new org.netbeans.lib.awtextra.AbsoluteConstraints(21, 115, -1, -1));

        btnConvertir.setText("Convertir");
        getContentPane().add(btnConvertir, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 183, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

 
    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnConvertir;
    public javax.swing.JComboBox<String> cmbConversion;
    public javax.swing.JLabel lblEntrada;
    public javax.swing.JLabel lblResultado;
    public javax.swing.JTextField txtEntrada;
    public javax.swing.JTextField txtResultado;
    // End of variables declaration//GEN-END:variables
}
