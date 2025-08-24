package co.edu.uniquindio.poo;

import java.util.ArrayList;

public class Veterinaria {
    private String nombre;
    private String Ubicacion;
    private String nit;
    private double valorBase;
    private Mascota[] listaMascotas;

    public Veterinaria(String nombre, String Ubicacion, String nit, double valorBase) {
        this.nombre = nombre;
        this.Ubicacion = Ubicacion;
        this.nit = nit;
        this.valorBase = valorBase;
    }
    public double calcularCosto(Mascota mascota) {
        double costo = valorBase;

        switch (mascota.getEspecie().toLowerCase()) {
            case "perro":
                costo += 20000;
                break;
            case "gato":
                costo += 15000;
                break;
            default:
                costo += 10000;
        }

        if (mascota.getEdad() > 10) {
            costo += 10000;
        }

        return costo;
    }

    public boolean agregarMascota(String nombre, String especie,
                                  String raza, int edad, String numIdentificacion,
                                  Propietario propietario) {

        Mascota nuevoMascota = new Mascota(nombre,especie, raza,edad,numIdentificacion, propietario);

        for (int i = 0; i < listaMascotas.length; i++) {
            if (listaMascotas[i] != null && listaMascotas[i].getNumIdentificacion().equals(numIdentificacion)) {
                return false;
            }
        }
        for (int i = 0; i < listaMascotas.length; i++) {
            if(listaMascotas[i] == null){
                listaMascotas[i] = nuevoMascota;
                return true;
            }
        }
        return false;
    }

    private int obtenerPosicionMascota(String numIdentificacion){
        for(int i = 0; i < listaMascotas.length; i++){
            if(listaMascotas[i] != null &&
                    listaMascotas[i].getNumIdentificacion().equals(numIdentificacion)){
                return i;
            }
        }
        return -1;
    }

    public boolean eliminarMascota(String numIdentificacion){
        int indexMascota = obtenerPosicionMascota(numIdentificacion);

        if(indexMascota == -1) return false;

        listaMascotas[indexMascota] = null;
        return true;
    }

    public boolean actualizarMascota(String nombre, String especie,
                                     String raza, byte edad, String numIdentificacion,
                                     String nombrePropietario, String numContacto){

        int indexMascota = obtenerPosicionMascota(numIdentificacion);
        if(indexMascota == -1) return false;

        Mascota actualizarMascota = listaMascotas[indexMascota];

        actualizarMascota.setNombre(nombre);
        actualizarMascota.setEspecie(especie);
        actualizarMascota.setRaza(raza);
        actualizarMascota.setEdad(edad);
        actualizarMascota.setNumIdentificacion(numIdentificacion);
        return true;
    }

    public Mascota obtenerMascota(String numIdentificacion){
        int indexMascota = obtenerPosicionMascota(numIdentificacion);
        if(indexMascota == -1) return null;

        return listaMascotas[indexMascota];
    }

    public Mascota[] obtenerListaMascotas(){
        return listaMascotas;
    }

}
