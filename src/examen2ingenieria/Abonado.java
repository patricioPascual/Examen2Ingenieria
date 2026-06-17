/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen2ingenieria;

/**
 *
 * @author patri
 */


public class Abonado {
    private String nombre;
    private int password; 

   
    public Abonado() {
    }

   
    public Abonado(String nombre, int password) {
        this.nombre = nombre;
        this.password = password;
    }

   
    public boolean validarIngreso(int psw) {
        return this.password == psw;
    }

    
    public void cambioPassword(String newPass) {
        this.password = Integer.parseInt(newPass);
    }

  
    public void delay(int mili) {
        try {
            Thread.sleep(mili);
        } catch (InterruptedException e) {
            System.out.println("Delay de " + mili + " milisegundos");
        }
    }

    public boolean abonadosDiferentes(Abonado c2) {
    
        if (c2 == null) return true;
        return !this.nombre.equals(c2.nombre) || this.password != c2.password;
    }

   
    public int getPassword() {
        return password;
    }
}
