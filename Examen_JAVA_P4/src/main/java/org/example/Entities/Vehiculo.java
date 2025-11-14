package org.example.Entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="Vehiculos")
public class Vehiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idVehiculo;
    @Column(name = "patente")
    private String patente;
    @Column(name = "marca")
    private String marca;
    @Column(name = "capacidadKg")
    private String capacidadKg;
    @OneToMany(mappedBy = "Vehiculo", fetch = FetchType.LAZY)
    private List<Envio> envios;

    public int getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(int idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getCapacidadKg() {
        return capacidadKg;
    }

    public void setCapacidadKg(String capacidadKg) {
        this.capacidadKg = capacidadKg;
    }

    public List<Envio> getEnvios() {
        return envios;
    }

    public void setEnvios(List<Envio> envios) {
        this.envios = envios;
    }
}