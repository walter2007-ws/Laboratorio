/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package profesores;
import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author Admin
 */
public class Materia {
   private String nrc;
   private String nombre;
   private int horas;
   private String carrera;
   private ArrayList<Estudiante> estudiantes;
    
   public Materia() {
      this.estudiantes = new ArrayList<>();
   }
    
   public Materia(String nrc, String nombre, int horas, String carrera) {
     this.nrc = nrc;
     this.nombre = nombre;
     this.horas = horas;
     this.carrera = carrera;
     this.estudiantes = new ArrayList<>();
   }
    
   public String getNrc() {
       return nrc;
   }
    
   public void setNrc(String nrc) {
       this.nrc = nrc;
   }
    
   public String getNombre() {
      return nombre;
   }
    
   public void setNombre(String nombre) {
       this.nombre = nombre;
   }
    
   public int getHoras() {
       return horas;
   }
   
   public void setHoras(int horas) {
       this.horas = horas;
   }
    
   public String getCarrera() {
       return carrera;
   }
    
   public void setCarrera(String carrera) {
       this.carrera = carrera;
   }
    
   public ArrayList<Estudiante> getEstudiantes() {
       return estudiantes;
   }
    
   public void setEstudiantes(ArrayList<Estudiante> estudiantes) {
       this.estudiantes = estudiantes;
   }
    
   public void registrarMateria(Scanner sc) {
       System.out.print("Ingrese el NRC: ");   
       nrc = sc.nextLine();
       System.out.print("Ingrese el nombre: ");
       nombre = sc.nextLine();
       System.out.print("Ingrese la cantidad de horas: ");
       horas = sc.nextInt();
       sc.nextLine();
       System.out.println("Ingrese la carrera: ");
       carrera = sc.nextLine();
   }
    
  public void mostrarMateria() {
    System.out.println("NRC: " + nrc + "\nNombre: " + nombre + "\nHoras: " + horas + "\nCarrera: " + carrera);
      if (estudiantes != null && !estudiantes.isEmpty()) {
        System.out.println("\nEstudiantes inscritos:");
        for (Estudiante est : estudiantes) {
            est.mostrarEstudiante();
            System.out.println();
            }
        }
    }
    
  public void registrarEstudiantes(Estudiante estudiante) {
     estudiantes.add(estudiante);
  }
}
