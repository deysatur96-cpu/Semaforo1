/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.semaforo;

import javax.swing.JOptionPane;

/**
 *
 * @author braya
 */
public class semaforo2 {
    
    // estos son los atributos con los que se estara trabajando
    
    private String colorActual;
    private int tiempoEspera;
    private boolean funcionando;
    
    // aplicacion del Getter y Setter
    
    public String getColorActual() {
        return colorActual;
    }
    public void setColorActual(String colorActual) {
        this.colorActual = colorActual;
    }
    public int getTiempoEspera() {
        return tiempoEspera;
    }
    public void setTiempoEspera(int tiempoEspera) {
        this.tiempoEspera = tiempoEspera;
    }
    public boolean isFuncionando() {
        return funcionando;
    }
    public void setFuncionando(boolean funcionando) {
        this.funcionando = funcionando;
    }
    
   
    // Metodos
    
    public void cambiarcolor(String NuevoColor){
        colorActual = NuevoColor;

        if (colorActual.equals("rojo")) {
        JOptionPane.showMessageDialog(null, 
            "El semáforo está en rojo. Los peatones pueden cruzar.",
            "Estado del Semáforo",
            JOptionPane.INFORMATION_MESSAGE);
    } 
        else if (colorActual.equals("amarillo")) {
        JOptionPane.showMessageDialog(null, 
            "El semáforo está en amarillo.los vehículos se preparan",
            "Estado del Semáforo",
            JOptionPane.WARNING_MESSAGE);
    } 
        else if (colorActual.equals("verde")) {
        JOptionPane.showMessageDialog(null, 
            "El semáforo está en verde. Los vehículos cruzan.",
            "Estado del Semáforo",
            JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    //esto modifica los atributos 
    //cambiarTiempo----- modifica colorActual
    //cambiarEstado----- tiempoEspera
    //contarRegresivo--- funcionando
    
    
     public void cambiarTiempo(int NuevoTiempo){
        tiempoEspera = NuevoTiempo;
}
      public void cambiarEstado(boolean NuevoEstado){
        funcionando = NuevoEstado;
}
      
      public void contarRegresivo(){
        for (int i = 5; i >= 1; i--){
        JOptionPane.showMessageDialog(null, 
            "Conteo: " + i, 
            "Cuenta Regresiva", 
            JOptionPane.PLAIN_MESSAGE);
        }
      }
}
