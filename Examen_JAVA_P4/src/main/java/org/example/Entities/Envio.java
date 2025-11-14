package org.example.Entities;

import jakarta.persistence.*;
import org.example.DTO.Vehiculos;

@Entity
@Table(name="Envios")
public class Envio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idEnvio;
    @Column(name = "destino")
    private String destino;
    @Column(name = "pesoKg")
    private double pesoKg;
    @Column(name = "costo")
    private double costo;
    @Column(name = "idVehiculo")
    private int idVehiculo;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idVehiculo")
    private Vehiculos vehiculo;

    public int getIdEnvio() {
        return idEnvio;
    }

    public void setIdEnvio(int idEnvio) {
        this.idEnvio = idEnvio;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public int getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(int idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public Vehiculos getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculos vehiculo) {
        this.vehiculo = vehiculo;
    }
}