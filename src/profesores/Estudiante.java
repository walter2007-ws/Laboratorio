/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package profesores;
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class Estudiante {
    private String nombre;
    private String id;
    private double nota;
    private String estado;
    
    public Estudiante() {
    }
    
    public Estudiante(String nombre, String id, double nota, String estado) {
        this.nombre = nombre;
        this.id = id;
        this.nota = nota;
        this.estado = estado;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public double getNota() {
        return nota;
    }
    
    public void setNota(double nota) throws Exception {
        if (nota < 0) {
            throw new Exception("La nota no puede ser negativa");
        }
        if (nota > 20) {
            throw new Exception("La nota no puede ser mayor a 20");
        }
        this.nota = nota;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public void ingresarEstudiante(Scanner sc) {
        System.out.print("Ingrese el nombre del estudiante: ");
        nombre = sc.nextLine();
        System.out.println("Ingrese la ID del estudiante: ");
        id = sc.nextLine();
        System.out.println("Ingrese las notas del estudiante: ");
        nota = sc.nextDouble();
        sc.nextLine();
    }
    
    public void mostrarEstudiante() {
        System.out.println("Nombre: " + nombre + "\nID: " + id + "\nNota: " + nota + "\nEstado: " + estado);   
    }
    
    public void aprobacionEstudiante() {
        if (nota >= 14) {
            estado = "Aprobado";
        } else {
            estado = "Reprobado";
        }
    }
}
