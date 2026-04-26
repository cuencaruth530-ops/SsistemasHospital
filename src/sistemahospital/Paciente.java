/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemahospital;

/**
 *
 * @author RUTH BERANIA
 */
public class Paciente {
    
   private String nombre;
   private  String apellido;
   private int edad;
   private String dni;
   private String diagnostico;
   
   public Paciente(){
   }
   
   public String getNombre(){
          return nombre;
   }
   public void setNombre(String nombre){
           this.nombre=nombre;
   }
   public String getApellido(){
          return nombre;
   }
   public void setApellido(String apellido){
           this.apellido=apellido;
   }
   public int getEdad(){
          return edad;
   }
   public void setEdad(int edad){
           this.edad=edad;
   }
     public String getDni(){
          return dni;
     
   }
   public void setDni(String dni){
           this.dni=dni;
   }
   public String getDiagnostico(){
          return diagnostico;
   }
   public void setDiagnostico(String diagnostico){
           this.diagnostico=diagnostico;
   }
   public void verDatos(){
       System.out.println("Paciente NOMBRE: "+this.nombre+" APELLIDO:"+
                this.apellido+" EDAD: "+this.edad+" DNI:"+this.dni+ "DIAGNOSTICO: "+this.diagnostico);
   }

}
