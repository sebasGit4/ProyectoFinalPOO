/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author sebas
 */
import Modelo.Frase;
import Modelo.Pictograma;

public class FraseControlador {

    private Frase frase;

    public FraseControlador() {
        frase = new Frase();
    }

    public void agregarPictograma(Pictograma p) {
        frase.agregarPictograma(p);
    }

    public void limpiarFrase() {
        frase.limpiarFrase();
    }
}
