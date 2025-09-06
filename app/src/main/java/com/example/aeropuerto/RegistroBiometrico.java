package com.example.aeropuerto;

public class RegistroBiometrico {
    public int id;
    public String nombre;
    public String nacionalidad;
    public String huella;
    public String iris;
    public double tiempo;
    public String fecha;
    public String resultado;

    public RegistroBiometrico(int id, String nombre, String nacionalidad, String huella, String iris, double tiempo, String fecha, String resultado) {
        this.id = id;
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.huella = huella;
        this.iris = iris;
        this.tiempo = tiempo;
        this.fecha = fecha;
        this.resultado = resultado;
    }
}

