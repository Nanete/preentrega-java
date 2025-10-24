package com.techlab.productos;

import java.util.Objects;

public class Producto {
  private static int NEXT_ID = 1;

  private final int id;      // autogenerado
  private String nombre;
  private double precio;
  private int stock;

  public Producto(String nombre, double precio, int stock) {
    setNombre(nombre);
    setPrecio(precio);
    setStock(stock);
    this.id = NEXT_ID++;
  }

  public int getId() { return id; }

  public String getNombre() { return nombre; }
  public void setNombre(String nombre) {
    if (nombre == null || nombre.isBlank())
      throw new IllegalArgumentException("Nombre no puede ser vacío.");
    this.nombre = nombre.trim();
  }

  public double getPrecio() { return precio; }
  public void setPrecio(double precio) {
    if (precio <= 0) throw new IllegalArgumentException("Precio debe ser > 0.");
    this.precio = precio;
  }

  public int getStock() { return stock; }
  public void setStock(int stock) {
    if (stock < 0) throw new IllegalArgumentException("Stock no puede ser negativo.");
    this.stock = stock;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Producto p)) return false;
    return id == p.id;
  }

  @Override
  public int hashCode() { return Objects.hash(id); }

  @Override
  public String toString() {
    return "Producto{id=%d, nombre='%s', precio=%.2f, stock=%d}"
        .formatted(id, nombre, precio, stock);
  }
}