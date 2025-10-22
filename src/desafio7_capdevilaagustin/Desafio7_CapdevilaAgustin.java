/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package desafio7_capdevilaagustin;

import vista.vistaConversor;
import modelo.Conversor;
import controlador.ControladorConversor;
public class Desafio7_CapdevilaAgustin {

    
    public static void main(String[] args) {
        vistaConversor vista = new vistaConversor();
        Conversor modelo = new Conversor();
        ControladorConversor controlador = new ControladorConversor(vista, modelo);
          vista.setVisible(true);

        
    }
    
}
