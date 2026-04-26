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
   
   public String getnombre(){
          return nombre;
   }
   public void setnombre(String nombre){
           this.nombre=nombre;
   }
   public String getapellido(){
          return nombre;
   }
   public void setapellido(String apellido){
           this.apellido=apellido;
   }
   public int getedad(){
          return edad;
   }
   public void setedad(int edad){
           this.edad=edad;
   }
     public String getdni(){
          return dni;
     
   }
   public void setdni(String dni){
           this.dni=dni;
   }
   public String getdiagnostico(){
          return diagnostico;
   }
   public void setdiagnostico(String diagnostico){
           this.diagnostico=diagnostico;
   }
   public void verDatos(){
       System.out.println("Paciente nOMBRE: "+this.nombre+" apellido:"+
                this.apellido+" edad: "+this.edad+" dni:"+this.dni+ "diagnostico: "+this.diagnostico);
   }
   
}
