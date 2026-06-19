
package com.mycompany.ejerciciopagina418;

import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author sebas
 */
public class Programadores {
    String nombreProgramador;
    String apellidosProgramador;
    Programadores(String nombreProgramador, String apellidosProgramador){
        this.apellidosProgramador=apellidosProgramador;
        this.nombreProgramador=nombreProgramador;
    }
    public void verificarLongitud(String[] p){
        if (p[0].length()>20 || p[1].length()>20){
            throw new IllegalArgumentException("El nombre y apellido deben tener menos de 20 caracteres.");
            
        }          
    }
    public void validarSoloTexto(String texto) throws IllegalArgumentException {
        if (texto.matches(".*\\d.*")) {
            throw new IllegalArgumentException("Los datos no pueden contener números.");
        }
    }
    public void validarNoVacio(String nombre, String apellido) throws IllegalArgumentException {
        if (nombre == null || nombre.trim().isEmpty() || apellido == null || apellido.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: El nombre y el apellido no pueden estar vacíos.");
    }
}
    public String obtenerNombreCompleto() {
        return this.nombreProgramador + " " + this.apellidosProgramador;
}
}
