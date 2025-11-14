package org.example.Services;

import java.time.LocalDate;
import java.util.List;

import org.example.DTO.Envios;
import org.example.Repositories.EnvioDAO;


public class EnvioService {

    private EnvioDAO envioDAO;



    public List<Envios> ObtenerEnvios(double pesoMin, double pesoMax, String destino) {

        if (pesoMin < 0 && pesoMax <0 && pesoMin > pesoMax) {
            throw new IllegalArgumentException("La fecha de inicio no puede ser posterior a la fecha de fin");
        }

        if (destino == null ){
            throw new IllegalArgumentException("El destino debe ser obligatorio");
        }

        return envioDAO.ObtenerEnvios(pesoMin, pesoMax, destino);
    }
}
