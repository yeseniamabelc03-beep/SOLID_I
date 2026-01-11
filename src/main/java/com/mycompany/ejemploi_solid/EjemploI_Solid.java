/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejemploi_solid;

/**
 *
 * @author USER
 */
public class EjemploI_Solid {

    public static void main(String[] args) {
        Cliente cliente = new Cliente();
        Vendedor vendedor = new Vendedor();
        Administrador admin = new Administrador();

        cliente.comprar();
        vendedor.vender();
        admin.administrar();
    }
}
