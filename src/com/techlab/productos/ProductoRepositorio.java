package com.techlab.productos;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ProductoRepositorio {
  private final List<Producto> data = new ArrayList<>();

  public Producto guardar(Producto p) {
    data.add(p);
    return p;
  }

  public List<Producto> listar() {
    return new ArrayList<>(data);
  }

  public Producto porId(int id) {
    return data.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
  }

  public List<Producto> porNombreContiene(String q) {
    if (q == null || q.isBlank()) return List.of();
    String s = q.toLowerCase();
    return data.stream()
        .filter(p -> p.getNombre().toLowerCase().contains(s))
        .collect(Collectors.toList());
  }

  public boolean eliminar(int id) {
    return data.removeIf(p -> p.getId() == id);
  }
}