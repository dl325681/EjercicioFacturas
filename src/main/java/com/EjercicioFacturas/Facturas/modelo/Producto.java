package com.EjercicioFacturas.Facturas.modelo;

public class Producto {

private String nombre;
private int precio;
private int unidades;







@Override
public String toString(){
    return "producto:" + nombre + "precio:" + precio;
}

public Producto() {
}


public Producto(String nombre, int precio, int unidades) {
    this.nombre = nombre;
    this.precio = precio;
    this.unidades = unidades;
}



public String getNombre() {
    return nombre;
}

protected void agregarAProveedor(){

}





public void setNombre(String nombre) {
    this.nombre = nombre;
}







public int getPrecio() {
    return precio;
}







public void setPrecio(int precio) {
    this.precio = precio;
}







public int getUnidades() {
    return unidades;
}







public void setUnidades(int unidades) {
    this.unidades = unidades;
}



}
