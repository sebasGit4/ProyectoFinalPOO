/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author sebas
 */

public class VozControlador {

    public void leer(String texto) {
        try {
            String comando = "powershell -Command \"Add-Type -AssemblyName System.Speech; " +
                "$voz = New-Object System.Speech.Synthesis.SpeechSynthesizer; " +
                "$voz.Speak('" + texto + "')\"";
            Runtime.getRuntime().exec(comando);
        } catch (Exception e) {
            System.out.println("Error al leer: " + e.getMessage());
        }
    }
}