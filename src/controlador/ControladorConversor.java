/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import vista.vistaConversor;
import modelo.Conversor;
import java.awt.event.*;
import javax.swing.JOptionPane;

public class ControladorConversor implements ActionListener {

    private vistaConversor vista;
    private Conversor modelo;

    public ControladorConversor(vistaConversor vista, Conversor modelo) {
        this.vista = vista;
        this.modelo = modelo;
        this.vista.btnConvertir.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double valor = Double.parseDouble(vista.txtEntrada.getText());
            String tipo = (String) vista.cmbConversion.getSelectedItem();
            double resultado;

            if (tipo.equals("Celsius a Fahrenheit")) {
                resultado = modelo.celsiusAFahrenheit(valor);
            } else {
                resultado = modelo.fahrenheitACelsius(valor);
            }

            vista.txtResultado.setText(String.format("%.2f", resultado));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Ingrese un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}