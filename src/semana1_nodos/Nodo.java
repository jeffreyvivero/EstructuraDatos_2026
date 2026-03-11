/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package semana1_nodos;

/**
 *
 * @author jeffr
 */
public class Nodo {
    int dato;
    Nodo siguiente;  // Nuestro "puntero" al siguiente enlace
    
    public Nodo(int dato){
        this.dato = dato;
        this.siguiente = null;
    }
    
}
