/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemahospital;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author RUTH BERANIA
 */
public class SistemaHospital {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        Paciente p1 = new Paciente();
        int sw = 0;
        
        System.out.println("Ingrese nombre:");
        p1.setNombre(sc.nextLine());
        
        System.out.println("Ingrese apellido:");
        p1.setApellido(sc.nextLine());
        
        while(sw == 0) {
            try {
                System.out.println("Ingrese edad:");
                p1.setEdad(sc.nextInt());
                sw = 1;
            } catch(IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            } catch(InputMismatchException e) {
                System.out.println("Error: debe ingresar un numero");
                sc.nextLine();
            }
        }
        
        sc.nextLine();
        System.out.println("Ingrese DNI:");
        p1.setDni(sc.nextLine());
        
        System.out.println("Ingrese diagnostico:");
        p1.setDiagnostico(sc.nextLine());
        
        p1.verDatos();
    }
}
    

