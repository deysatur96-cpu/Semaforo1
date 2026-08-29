/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.semaforo;
/**
 *
 * @author braya
 */
public class Semaforo {
   
    
    public static void main(String[] args) {
        
        
        // crear la instaancia y mostrar resultados
        semaforo2 misemaforo = new semaforo2();
        
        misemaforo.cambiarcolor("rojo");
        misemaforo.contarRegresivo();
        misemaforo.cambiarcolor("amarillo");
        misemaforo.contarRegresivo();
        misemaforo.cambiarcolor("verde");
    }
    
}

