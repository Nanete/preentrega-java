package com.techlab.pedidos;

import com.techlab.excepciones.StockInsuficienteException;
import com.techlab.productos.Producto;
import com.techlab.productos.ProductoService;

import java.util.ArrayList;
import java.util.List;

public class PedidoService {
  private final ProductoService productos;
  private final List<Pedido> pedidos = new ArrayList<>();

  public PedidoService(ProductoService productos) {
    this.productos = productos;
  }

  public Pedido prepararPedido(List<LineaPedido> lineas) throws StockInsuficienteException {
    for (LineaPedido l : lineas) {
      Producto p = l.getProducto();
      if (l.getCantidad() > p.getStock()) {
        throw new StockInsuficienteException(
            "Stock insuficiente para '" + p.getNombre() +
                "': pedido " + l.getCantidad() + ", disponible " + p.getStock());
      }
    }
    return new Pedido(lineas);
  }

  public void confirmarPedido(Pedido pedido) {
    pedido.getLineas().forEach(l ->
        productos.descontarStock(l.getProducto().getId(), l.getCantidad()));
    pedidos.add(pedido);
  }

  public List<Pedido> listar() { return new ArrayList<>(pedidos); }
}