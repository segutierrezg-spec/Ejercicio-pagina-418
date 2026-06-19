/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopagina418;

/**
 *
 * @author sebas
 */
public class Equipo {
    String n;
    String l;
    String u;
    String t;
    Equipo(String n, String u, String l, String t){
        this.n=n;
        this.u=u;
        this.l=l;
        this.t=t;
    }
    static String[] array(String n,String  u,String  l,String t){
        String[] definicionEquipo =  {n,u,l,t};
        return definicionEquipo;
    }
    static String getname(String[] f){
        return f[0];
    }
    static String getuniversity(String[] f){
        return f[1];
    }
    static String getlanguage(String[] f){
        return f[2];
    }

}