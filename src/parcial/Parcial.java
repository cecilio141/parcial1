/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package parcial;

import java.util.Scanner;
import static parcial.LanchaTuristica.TipoMotor.DIESEL;
import static parcial.LanchaTuristica.TipoMotor.ELECTRICO;
import static parcial.LanchaTuristica.TipoMotor.NAFTA;

/**
 *
 * @author User1
 */
public class Parcial {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        EmpresaTurismo empresaTurismo = new EmpresaTurismo("TurismoExpress");
        
        //Vehiculo v1 = new VanEjecutiva(false, "asdf","asdf",20,2015);
        
        
         Scanner scanner = new Scanner(System.in);

        int numero;
        
        do {

            System.out.println("=== MENU DE GESTION DE TURISMO ===");
            System.out.println("1)_Agregar vehiculo");
            System.out.println("2)_Mostrar todos los vehiculos");
            System.out.println("3)_Realizar servicio turistico");
            System.out.println("4)_Buscar Vehiculo por patente");
            System.out.println("5)_Mostrar vehiculos con capacidad mayor a un valor ingresado");
            System.out.println("6)_Mostrar vehiculos por anio de fabricacion decendente");
            System.out.println("7)_Mostrar vehiculos ordenados por capacidad de pasajeros descendente");
            System.out.println("8)_Salir");

            numero = scanner.nextInt();
            
            switch(numero){
                
                
                case 1:
                    System.out.println("Ingrese la patente del vehiculo");
                    String patente = scanner.next();
                    System.out.println("Ingrese la marca del vehiculo");
                    String marca = scanner.next();
                    System.out.println("Ingrese la cantidad de pasajeros");
                    int pasajeros = scanner.nextInt();
                    System.out.println("Ingrese el anio de fabricacion del vehiculo, recuerde que no debe ser menor a 1990");
                    int anioFabricacion = scanner.nextInt();
                    System.out.println("Que tipo de vehiculo desea agregar?");
                    System.out.println("1)_Colectivo");
                    System.out.println("2)_Van Ejecutiva");
                    System.out.println("3)_Lancha Turistica");
                    
                    int tipo = scanner.nextInt();
                    Vehiculo vehiculo = null;
                    
                    switch(tipo){
                        case 1 -> {
                            System.out.println("Cuantas cantidad de piso tiene el colectivo (1 o 2)");
                            int pisos = scanner.nextInt();
                            vehiculo = new ColectivoTuristico(pisos, patente, marca, pasajeros, anioFabricacion);
                    }
                        case 2 -> {
                            System.out.println("Tiene aire la Van Ejecutiva?");
                            System.out.println("1)_Si");
                            System.out.println("2)_No");
                            int bool = scanner.nextInt();
                            while(bool != 1 && bool != 2){
                                System.out.println("Ingrese un valor valido");
                            }
                            if(bool == 1){
                                vehiculo = new VanEjecutiva(true, patente, marca, pasajeros, anioFabricacion);
                            }else{
                                vehiculo = new VanEjecutiva(false, patente, marca, pasajeros, anioFabricacion);
                            }
                    }
                        case 3 -> {
                            System.out.println("Ingrese el tipo de motor de la lancha");
                            System.out.println("1)_Nafta");
                            System.out.println("2)_Diesel");
                            System.out.println("3)_Electrico");
                            int valor = scanner.nextInt();
                            while(valor != 1 && valor != 2 && valor != 3){
                                System.out.println("Ingrese un valor valido");
                            }
                            switch(valor){
                                case 1 -> vehiculo = new LanchaTuristica(NAFTA, patente, marca, pasajeros, anioFabricacion);
                                case 2 -> vehiculo = new LanchaTuristica(DIESEL, patente, marca, pasajeros, anioFabricacion);
                                case 3 -> vehiculo = new LanchaTuristica(ELECTRICO, patente, marca, pasajeros, anioFabricacion);
                            }
                    }

                            
                    }
                 empresaTurismo.agregarVehiculo(vehiculo);

                case 2:
                    System.out.println("|Tipo              |Patente           |Marca             |Capacidad         |Anio              |DatoEspecifico    ");
                    empresaTurismo.mostrarVehiculos();
                    break;
                case 3:
                    break;
                case 4:
                    System.out.println("Ingrese la patente de la cual desea obtener datos");
                    String patentes = scanner.next();
                    empresaTurismo.buscarVehiculoPorPatente(patentes);
                    break;
                case 5:
                    System.out.println("Ingrese la cantidad minima de pasajeros de los vehiculos que desea obtener");
                    int pasajero = scanner.nextInt();
                    empresaTurismo.mostrarVehiculosConMayorCapacidad(pasajero);
                case 6:
                    empresaTurismo.ordenarPorAnio();
                        
                    
    }
    
        } while(numero != 8);
        
        
    }
}
