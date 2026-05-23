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
public class VanEjecutiva extends Vehiculo {
    private boolean aireAcondicionado;

    public VanEjecutiva(boolean aireAcondicionado, String patente, String marca, int capacidadPasajeros, int anioFabricacion) {
        super(patente, marca, capacidadPasajeros, anioFabricacion);
        this.aireAcondicionado = aireAcondicionado;
    }

    public String getAire() {
        if(this.aireAcondicionado){
            return "Si";
        }else{
            return "No";
        }
    }
    
    
    
    @Override
    public String toString() {
        return "|Van Ejecutiva |"+this.patente+"            |"+this.marca+"            |"+this.capacidadPasajeros+"                  |"+this.anioFabricacion+"                "+"Aire "+this.getAire();
    }

    @Override
    public void servicioTuristico() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
