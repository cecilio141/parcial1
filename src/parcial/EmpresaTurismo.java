/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parcial;

import java.util.ArrayList;

/**
 *
 * @author User1
 */
public class EmpresaTurismo {
    protected String nombre;
    protected ArrayList<Vehiculo> vehiculos;

    public EmpresaTurismo(String nombre) {
        this.nombre = nombre;
        this.vehiculos = new ArrayList<>();
    }
    
        public void agregarVehiculo(Vehiculo vehiculo) throws Exception{
        for(Vehiculo v: vehiculos){
            if (v.getPatente().equals(vehiculo.getPatente())){
                
                throw new Exception ("Ya hay un vehiculo con esa patente");
            }             
            
        }
        System.out.println("Vehiculo agregado exitosamente");
        vehiculos.add(vehiculo);
    }

        public void mostrarVehiculos(){
            System.out.println("|Tipo              |Patente           |Marca             |Capacidad         |Anio              |DatoEspecifico    ");
            for (Vehiculo v: vehiculos){
            if(v instanceof ColectivoTuristico){
                System.out.println(v.toString());
            }
            if(v instanceof VanEjecutiva){
                System.out.println(v.toString());
            }
            if(v instanceof LanchaTuristica){
                System.out.println(v.toString());
            }
                }
        }
        
        public void buscarVehiculoPorPatente(String patente){
            for (Vehiculo v: vehiculos){
                if(patente.equals(v.getPatente())){
                    System.out.println("|Tipo              |Patente           |Marca             |Capacidad         |Anio              |DatoEspecifico    ");
                    System.out.println(v.toString());
                }else{
                    System.out.println("No tenemos ningun vehiculo registrado con esa patente");
                }
            }
        }
        
        public void mostrarVehiculosConMayorCapacidad(int numero){
            int contador = 0;
            for(Vehiculo v: vehiculos){
                if(v.capacidadPasajeros > numero){
                    contador++;
                    System.out.println("|Tipo              |Patente           |Marca             |Capacidad         |Anio              |DatoEspecifico    ");
                    System.out.println(v.toString());
                }
            }if(contador == 0){
                System.out.println("No se encontraron vehiculos con esa cantidad minima de pasajeros");
            }
        }
        
    public void ordenarPorAnio(){

    for(int i = 0; i < vehiculos.size() - 1; i++){

        for(int j = 0; j < vehiculos.size() - 1; j++){

            if(vehiculos.get(j).getAnioFabricacion() < vehiculos.get(j+1).getAnioFabricacion()){

                Vehiculo aux = vehiculos.get(j);

                vehiculos.set(j, vehiculos.get(j + 1));

                vehiculos.set(j + 1, aux);
            }
        }
        System.out.println(vehiculos.get(i));
    }
}
    
    
}
