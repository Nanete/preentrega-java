package com.techlab.productos;

import java.util.List;

public class ProductoService {
  private final ProductoRepositorio repo = new ProductoRepositorio();

  public Producto crear(String nombre, double precio, int stock) {
    return repo.guardar(new Producto(nombre, precio, stock));
  }

  public List<Producto> listar() { return repo.listar(); }

  public Producto buscarPorId(int id) { return repo.porId(id); }

  public List<Producto> buscarPorNombre(String q) { return repo.porNombreContiene(q); }

  public void actualizarPrecio(int id, double nuevo) {
    var p = repo.porId(id);
    if (p != null) p.setPrecio(nuevo);
  }

  public void actualizarStock(int id, int nuevo) {
    var p = repo.porId(id);
    if (p != null) p.setStock(nuevo);
  }

  public boolean eliminar(int id) { return repo.eliminar(id); }

  // usado por pedidos
  public void descontarStock(int idProducto, int cantidad) {
    var p = repo.porId(idProducto);
    if (p != null) p.setStock(p.getStock() - cantidad);
  }
}