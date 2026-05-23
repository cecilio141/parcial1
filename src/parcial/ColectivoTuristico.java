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
public class ColectivoTuristico extends Vehiculo{
    private int cantidadPisos;

    public ColectivoTuristico(int cantidadPisos, String patente, String marca, int capacidadPasajeros, int anioFabricacion) {
        super(patente, marca, capacidadPasajeros, anioFabricacion);
        this.cantidadPisos = validarPisos(cantidadPisos);
    }
    
    private int validarPisos(int piso){
        Scanner sc = new Scanner(System.in);
        while (piso <1 || piso > 2){
            System.out.println("Ingrese una cantidad de pisos valida (minimo 1 maximo 2)");
            piso = sc.nextInt();
        }
        return piso;
    }
    
    

    @Override
    public String toString() {
        return "|ColectivoTuristico|"+this.patente+"            |"+this.marca+"           |"+this.capacidadPasajeros+"                |"+this.anioFabricacion+"            "+"Cantidad pisos: "+this.cantidadPisos;
    }
    
    

    @Override
    public void servicioTuristico() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
