/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.christiangarcia.model;

/**
 *
 * @author informatica
 */
public class Animal {
    private String Nombre;
    private String Color;
    private int edad;
    private double Peso;
    private double Altura;
    
    //Método
    private void hablar(){
        System.out.println("El animal emite sonido");
    }
    public String getNombre(String nombre){
        return this.Nombre;
    }
    public void setColor(String color){
        this.Color = color;
    }
    public int getEdad(String edad){
        return this.edad;
    }
    public void setedad(String edad){
        this.edad = edad;
    }
    public int getAltura(String altura){
        return this.altura;
    }
    public void setEdad(String edad){
        this.edad = altura;
    }
    public double getPeso(String peso){
        return this.Peso;
    }
    public void setPeso(String peso){
        this.peso = peso;
    }
}
