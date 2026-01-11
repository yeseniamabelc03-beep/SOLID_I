/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejemploi_solid;

/**
 *
 * @author USER
 */
public class Vendedor  implements PuedeVender {
     @Override
    public void vender() {
        System.out.println("El vendedor esta vendiendo un producto");
    }
}
