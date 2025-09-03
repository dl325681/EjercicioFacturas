package com.EjercicioFacturas.Facturas.modelo;

public class Cliente {


 private String nombre;



 public Cliente(){}


 public Cliente(String nombre) {
    this.nombre = nombre;
}


 @Override
 public String toString() {
    return nombre;
 }


 public String getNombre() {
    return nombre;
 }


 public void setNombre(String nombre) {
    this.nombre = nombre;
 }



}
