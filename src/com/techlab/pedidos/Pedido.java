package com.techlab.pedidos;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
  private static int NEXT_ID = 1;

  private final int id;
  private final LocalDateTime fecha;
  private final List<LineaPedido> lineas = new ArrayList<>();

  public Pedido(List<LineaPedido> lineas) {
    this.id = NEXT_ID++;
    this.fecha = LocalDateTime.now();
    this.lineas.addAll(lineas);
  }

  public int getId() { return id; }
  public LocalDateTime getFecha() { return fecha; }
  public List<LineaPedido> getLineas() { return new ArrayList<>(lineas); }

  public double total() {
    return lineas.stream().mapToDouble(LineaPedido::subtotal).sum();
  }
}