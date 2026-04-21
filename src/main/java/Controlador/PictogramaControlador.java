/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author sebas
 */
import Modelo.Pictograma;
import java.util.ArrayList;

public class PictogramaControlador {

    private ArrayList<Pictograma> listaPictogramas;

    public PictogramaControlador() {
        listaPictogramas = new ArrayList<>();
    }

    public void cargarPictogramas() {
        listaPictogramas.add(new Pictograma("Agua", "imagenes/agua.png", "Necesidades"));
        listaPictogramas.add(new Pictograma("Comida", "imagenes/comida.png", "Necesidades"));
        listaPictogramas.add(new Pictograma("Baño", "imagenes/baño.png", "Baño"));
        listaPictogramas.add(new Pictograma("Feliz", "imagenes/feliz.png", "Emociones"));
        listaPictogramas.add(new Pictograma("Triste", "imagenes/triste.png", "Emociones"));
        listaPictogramas.add(new Pictograma("Dolor", "imagenes/dolor.png", "Emociones"));
        listaPictogramas.add(new Pictograma("Casa", "imagenes/casa.png", "Lugares"));
        listaPictogramas.add(new Pictograma("Colegio", "imagenes/colegio.png", "Lugares"));
    }

    public ArrayList<Pictograma> getListaPictogramas() {
        return listaPictogramas;
    }

    public void setListaPictogramas(ArrayList<Pictograma> listaPictogramas) {
        this.listaPictogramas = listaPictogramas;
    }
    
    //metodo que recibe el nombre de una categoría y devuelve solo los pictogramas que pertenecen a ella.

    public ArrayList<Pictograma> getPorCategoria(String categoria) {
        ArrayList<Pictograma> filtrados = new ArrayList<>();
        for (Pictograma p : listaPictogramas) {
            if (p.getCategoria().equals(categoria)) {
                filtrados.add(p);
            }
        }
        return filtrados;
    }
    
        public void agregarPictograma(Pictograma p) {
        listaPictogramas.add(p);
    }

    public void eliminarPictograma(Pictograma p) {
        listaPictogramas.remove(p);
    }
}
