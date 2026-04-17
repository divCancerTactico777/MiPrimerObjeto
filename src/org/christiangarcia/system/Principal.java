/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.christiangarcia.system;

import org.christiangarcia.model.Perro;
import org.christiangarcia.model.Gato;

/**
 *
 * @author informatica
 */
public class Principal {
    
    public static void main(String[] args) {
        //Instancia de clase PERRO 
        Perro Rayquaza = new Perro();
        System.out.println("Nombre: "+ Rayquaza.getNombre()+".");
        Rayquaza.setNombre("Rayquaza");
        System.out.println("Nombre despues del set. "+ Rayquaza.getNombre()); 
        
        //Color
        
        Perro Verde = new Perro();
        System.out.println("Color: "+ Verde.getColor()+".");
        Verde.setColor("Verde");
        System.out.println("Color despues del set. "+ Verde.getNombre());
        Rayquaza.ladrar(); 
        
        System.out.println("Rayquaza esta validado por el SAT");
        
//        Gato WorldDestroyer = new Gato("Rayquaza","Verde");
//    
//        WorldDestroyer.mauyar();
//        
//        System.out.println("WorldDestroyer esta validado por el SAT");
        
    }
}















