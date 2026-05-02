/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author sebas
 */
import com.sun.speech.freetts.Voice;
import com.sun.speech.freetts.VoiceManager;

public class VozControlador {
    
    private Voice voz;
    
    public void leer(String texto){
    
        System.out.println("Leyendo: " + texto);
    }
}
