/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejemploi_solid;

/**
 *
 * @author USER
 */
public class Administrador implements PuedeAdministrar{
    @Override
    public void administrar() {
        System.out.println("El administrador esta gestionando la tienda");
    }
}
