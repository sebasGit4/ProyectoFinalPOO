/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author sebas
 */
import java.util.ArrayList;

public class Frase {

    private ArrayList<Pictograma> pictogramas;

    public Frase() {
        this.pictogramas = new ArrayList<>();
    }

    public void agregarPictograma(Pictograma p) {
        pictogramas.add(p);
    }

    public void limpiarFrase() {
        pictogramas.clear();
    }

    public ArrayList<Pictograma> getPictogramas() {
        return pictogramas;
    }

    public void setPictogramas(ArrayList<Pictograma> pictogramas) {
        this.pictogramas = pictogramas;
    }
    
    //metodo puente entre los pictogramas seleccionados y la voz
    //uniendo los nombres de todos los pictogramas que el usuario fue seleccionando
    public String getTextoCompleto() {
        String texto = "";
        for (Pictograma p : pictogramas) {
            texto = texto + p.getNombre() + " ";
        }
        return texto;
    }
}
