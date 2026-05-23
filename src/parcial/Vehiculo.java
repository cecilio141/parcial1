/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parcial;

import java.util.Scanner;

/**
 *
 * @author User1
 */
public abstract class Vehiculo {
    protected String patente;
    protected String marca;
    protected int capacidadPasajeros;
    protected int anioFabricacion;

    public Vehiculo(String patente, String marca, int capacidadPasajeros, int anioFabricacion) {
        this.patente = validarVacios(patente);
        this.marca = validarVacios(marca);
        this.capacidadPasajeros = validarPasajeros(capacidadPasajeros);
        this.anioFabricacion = validarAnio(anioFabricacion);
    }

    public String getPatente() {
        return patente;
    }
    
     private String validarVacios(String vacios){
     Scanner sc = new Scanner(System.in);
     while (vacios == null){
            System.out.println("Ingrese una cantidad de pisos valida (minimo 1 maximo 2)");
            vacios = sc.nextLine();
        }
        return vacios;
    }
    
     private int validarAnio(int anio){
     Scanner sc = new Scanner(System.in);
     while (anio < 1990 || anio > 2026){
            System.out.println("Ingrese un anio superior a 1990 y no superior a nuestro anio actual");
            anio = sc.nextInt();
        }
        return anio;
    }
      
     private int validarPasajeros(int pasajeros){
     Scanner sc = new Scanner(System.in);
     while (pasajeros < 1){
            System.out.println("Ingrese una cantidad de pasajeros valido");
            pasajeros = sc.nextInt();
        }
        return pasajeros;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }
     
     

    @Override
    public String toString() {
        return "Vehiculo{" + '}';
    }
     
         
        

    
    public abstract void servicioTuristico();
}
