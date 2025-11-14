package org.example.Services;

import java.util.List;

import org.example.DTO.Vehiculos;
import org.example.Entities.Vehiculo;
import org.example.Repositories.VehiculoDAO;

public class VehiculoService {

    private VehiculoDAO vehiculoDAO;

    public  VehiculoService( VehiculoDAO vehiculoDAO)
    {
        this.vehiculoDAO = vehiculoDAO;
    }

    public void CrearVehiculo(Vehiculos vehiculo) {

        if (vehiculo.getPatente() == null || vehiculo.getPatente().isEmpty()) {
            throw new IllegalArgumentException("La patente es obligatoria");
        }
        if (vehiculo.getMarca() == null || vehiculo.getMarca().isEmpty()) {
            throw new IllegalArgumentException("El apellido es obligatorio");
        }
        if (vehiculo.getCapacidadKg()  <0  ) {
            throw new IllegalArgumentException("El teléfono debe tener al menos 10 dígitos");
        }


        vehiculoDAO.CrearVehiculo(vehiculo);
    }

    public List<Vehiculos> ObtenerVehiculos() {
        return vehiculoDAO.ObtenerVehiculos();
    }

    public void ActualizarVehiculo(Integer idVehiculo, String patente, String marca, double capacidadKg) {

        if (idVehiculo == null || idVehiculo <= 0) {
            throw new IllegalArgumentException("ID de paciente no válido");
        }


        if (patente == null || patente.isEmpty()) {
            throw new IllegalArgumentException("La patente es obligatoria");
        }
        if (marca == null || marca.isEmpty()) {
            throw new IllegalArgumentException("La marca es obligatoria");
        }
        if (capacidadKg <0) {
            throw new IllegalArgumentException("La capacidad no puede ser negativa");
        }



        vehiculoDAO.ActualizarVehiculo(idVehiculo, marca, patente, capacidadKg);
    }

    public void EliminarVehiculo(Integer idVehiculo) {
        if (idVehiculo == null || idVehiculo <= 0) {
            throw new IllegalArgumentException("ID de paciente no válido");
        }

        vehiculoDAO.EliminarVehiculo(idVehiculo);
    }
}