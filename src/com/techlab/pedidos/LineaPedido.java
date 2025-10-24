package com.techlab.pedidos;

import com.techlab.productos.Producto;

public class LineaPedido {
  private final Producto producto;
  private final int cantidad;

  public LineaPedido(Producto producto, int cantidad) {
    if (producto == null) throw new IllegalArgumentException("Producto requerido.");
    if (cantidad <= 0) throw new IllegalArgumentException("Cantidad debe ser > 0.");
    this.producto = producto;
    this.cantidad = cantidad;
  }

  public Producto getProducto() { return producto; }
  public int getCantidad() { return cantidad; }

  public double subtotal() {
    return producto.getPrecio() * cantidad;
  }
}