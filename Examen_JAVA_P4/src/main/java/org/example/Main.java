package org.example;

import java.time.LocalDate;

import org.example.DTO.Vehiculos;

import org.example.Repositories.VehiculoDAO;
import org.example.Services.VehiculoService;


public class Main {

    public static void main(String[] args) {


        VehiculoService vehiculoService = new VehiculoService(new VehiculoDAO());


        try {
            Vehiculos nuevoVehiculo = new Vehiculos( "AB013GT", "Peugeot", 4200);
            vehiculoService.CrearVehiculo(nuevoVehiculo);
            System.out.println("Paciente creado con éxito");

        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear paciente: " + e.getMessage());
        }


        try {
            System.out.println("Listado de pacientes:");
            vehiculoService.ObtenerVehiculos().forEach(vehiculo -> {
                System.out.println(vehiculo.getMarca() + " " );
            });
        } catch (Exception e) {
            System.out.println("Error al obtener pacientes: " + e.getMessage());
        }


        try {
            vehiculoService.ActualizarVehiculo(1, "AB013GT", "Peugeot", 4200);
            System.out.println("Vehiculo actualizado con éxito");
        } catch (IllegalArgumentException e) {
            System.out.println("Error al actualizar vehiculo: " + e.getMessage());
        }


        try {
            vehiculoService.EliminarVehiculo(1);
            System.out.println("Vehiculo eliminado con éxito");
        } catch (IllegalArgumentException e) {
            System.out.println("Error al eliminar vehiculo: " + e.getMessage());
        }
    }
}