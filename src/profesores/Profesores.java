/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package profesores;
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class Profesores {
    public static void main(String[] args) {
       Profesor pr = new Profesor();
       Materia mat = new Materia();
       Scanner sc = new Scanner(System.in);
       Estudiante est = new Estudiante();
       int op;
        boolean b = true;
        
        do {
            System.out.println("\n=========MENU=========");
            System.out.println("1. Registrar Profesor");
            System.out.println("2. Agregar Materia");
            System.out.println("3. Agregar Estudiante");
            System.out.println("4. Mostrar Profesor");
            System.out.println("5. Mostrar Materia");
            System.out.println("6. Mostrar Estudiante");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            op = sc.nextInt();
            sc.nextLine();
            
            switch(op) {
                case 1:
                    pr.registrarProfesor(sc);
                    break;
                case 2:
                    mat.registrarMateria(sc);
                    pr.agregarMateria(mat);
                    break;
                case 3:
                    est = new Estudiante();
                    est.ingresarEstudiante(sc);
                    est.aprobacionEstudiante();
                    mat.registrarEstudiantes(est);
                    break;
                case 4:
                    pr.mostrarProfesor();
                    break;
                case 5:
                    mat.mostrarMateria();
                    break;
                case 6:
                    est.mostrarEstudiante();
                    break;
                case 0:
                    b = false;
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            } 
        } while(b);
        
        sc.close();
    }
}
