package com.EjercicioFacturas.Facturas.servicios;

public class ServicioCliente {

    private static ServicioFactura instancia;



public static ServicioFactura getInstancia() {
if(instancia == null) {
    instancia = new ServicioFactura();
}
return instancia;

}


}
