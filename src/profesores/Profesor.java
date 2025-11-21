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
public class Profesor {
    private int id;
    private String nombre;
    private String apellido;
    private String departamento;
    private Materia materia;
    
    public Profesor() {
    }
    
    public Profesor(int id, String nombre, String apellido, String departamento, Materia materia) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.departamento = departamento;
        this.materia = materia;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getApellido() {
        return apellido;
    }
    
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
    public String getDepartamento() {
        return departamento;
    }
    
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    
    public Materia getMateria() {
        return materia;
    }
    
    public void setMateria(Materia materia) {
        this.materia = materia;
    }
    
    public void registrarProfesor(Scanner sc) {
        System.out.println("Ingrese la ID: ");
        id = sc.nextInt();
        sc.nextLine();
        System.out.println("Ingrese el nombre: ");
        nombre = sc.nextLine();
        System.out.println("Ingrese el apellido: ");
        apellido = sc.nextLine();
        System.out.println("Ingrese el departamento al que pertenece: ");
        departamento = sc.nextLine();
    }
    
    public void mostrarProfesor() {
        System.out.println("ID: " + id + "\nNombre: " + nombre + "\nApellido: " + apellido + "\nDepartamento: " + departamento);
        if (materia != null) {
            materia.mostrarMateria();
        }
    }
    
    public void agregarMateria(Materia mat) {
        this.materia = mat;
    }
}
