package org.example.DTO;

public class Vehiculos {
    private int idVehiculo;
    private String patente;
    private String marca;
    private double capacidadKg;

    public Vehiculos(String patente, String marca, double capacidadKg) {
        this.patente=patente;
        this.marca=marca;
        this.capacidadKg=capacidadKg;
    }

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

    public double getCapacidadKg() {
        return capacidadKg;
    }

    public void setCapacidadKg(double capacidadKg) {
        this.capacidadKg = capacidadKg;
    }
}
