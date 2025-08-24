package co.edu.uniquindio.poo;

public class Mascota {
    private String nombre;
    private String especie;
    private String raza;
    private int edad;
    private String numIdentificacion;
    private Propietario propietario;

    public Mascota(String nombre, String especie, String raza, int edad, String numIdentificacion, Propietario propietario) {
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.numIdentificacion = numIdentificacion;
        this.propietario = this.propietario;
    }
 public String getNombre() {
        return nombre;
 }
 public void setNombre(String nombre) {
        this.nombre = nombre;
 }
 public String getEspecie() {
        return especie;
 }
 public void setEspecie(String especie) {
        this.especie = especie;
 }
 public String getRaza() {
        return raza;
 }
 public void setRaza(String raza) {
        this.raza = raza;
 }
 public int getEdad() {
        return edad;
 }
 public void setEdad(int edad) {
        this.edad = edad;
 }
 public String getNumIdentificacion() {
        return numIdentificacion;
 }
public void setNumIdentificacion(String numIdentificacion) {
        this.numIdentificacion = numIdentificacion;
}
}
