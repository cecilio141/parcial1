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
public class LanchaTuristica extends Vehiculo{

    private String TipoMotor;


    public enum TipoMotor{
        NAFTA,
        DIESEL,
        ELECTRICO
    };

    public LanchaTuristica(TipoMotor tipoMotor, String patente, String marca, int capacidadPasajeros, int anioFabricacion) {
        super(patente, marca, capacidadPasajeros, anioFabricacion);
        
    }
    
    @Override
    public String toString() {
        return "|Lancha Turistica |"+this.patente+"            |"+this.marca+"            |"+this.capacidadPasajeros+"                  |"+this.anioFabricacion+"                |"+TipoMotor;
    }
    
    @Override
    public void servicioTuristico() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
    
    
}
