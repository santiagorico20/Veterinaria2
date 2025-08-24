package co.edu.uniquindio.poo;

import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Crear la veterinaria
        Veterinaria nuevaVeterinaria = new Veterinaria("Vida Animal", "123", "Calle 45");

        // Agregar primera mascota
        boolean respuestaCreacion = nuevaVeterinaria.agregarMascota(
                "Princesa", "Perro", "Pincher", "3", "12345678", "Jairo");
        JOptionPane.showMessageDialog(null, nuevaVeterinaria.obtenerListaMascotas());
        if (respuestaCreacion) {
            JOptionPane.showMessageDialog(null, "Mascota agregada correctamente");
        } else {
            JOptionPane.showMessageDialog(null, "Mascota no agregada");
        }

        // Agregar segunda mascota
        boolean respuestaCreacion2 = nuevaVeterinaria.agregarMascota(
                "Boss", "Perro", "Pitbull", "3", "876543", "Juan");
        if (respuestaCreacion2) {
            JOptionPane.showMessageDialog(null, "Mascota agregada correctamente");
        } else {
            JOptionPane.showMessageDialog(null, "Mascota no agregada");
        }

        // Mostrar lista final
        JOptionPane.showMessageDialog(null, nuevaVeterinaria.obtenerListaMascotas());
    }
}