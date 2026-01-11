/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejemploi_solid;

/**
 *
 * @author USER
 */
public class Cliente implements PuedeComprar{
    @Override
    public void comprar() {
        System.out.println("El cliente esta realizando una compra");
    }
}
