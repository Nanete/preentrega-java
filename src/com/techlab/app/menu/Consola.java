package com.techlab.app.menu;

import com.techlab.excepciones.StockInsuficienteException;
import com.techlab.pedidos.LineaPedido;
import com.techlab.pedidos.Pedido;
import com.techlab.pedidos.PedidoService;
import com.techlab.productos.Producto;
import com.techlab.productos.ProductoService;
import com.techlab.util.Inputs;

import java.util.ArrayList;
import java.util.List;

public class Consola {
  private final ProductoService productos = new ProductoService();
  private final PedidoService pedidos = new PedidoService(productos);

  public void iniciar() {
    int op;
    do {
      mostrarMenu();
      op = Inputs.leerEntero("Elija una opción: ");
      switch (op) {
        case 1 -> agregarProducto();
        case 2 -> listarProductos();
        case 3 -> buscarActualizarProducto();
        case 4 -> eliminarProducto();
        case 5 -> crearPedido();
        case 6 -> listarPedidos();
        case 7 -> System.out.println("Saliendo...");
        default -> System.out.println("Opción inválida.");
      }
      System.out.println();
    } while (op != 7);
  }

  private void mostrarMenu() {
    System.out.println("""
                ============================
                SISTEMA DE GESTIÓN - TECHLAB
                ============================
                1) Agregar producto
                2) Listar productos
                3) Buscar/Actualizar producto
                4) Eliminar producto
                5) Crear un pedido
                6) Listar pedidos
                7) Salir
                """);
  }

  private void agregarProducto() {
    String nombre = Inputs.leerTexto("Nombre: ");
    double precio = Inputs.leerDouble("Precio (double): ", v -> v > 0, "Debe ser > 0");
    int stock = Inputs.leerEntero("Stock (int): ", v -> v >= 0, "No puede ser negativo");

    Producto p = productos.crear(nombre, precio, stock);
    System.out.println("✅ Producto creado: " + p);
  }

  private void listarProductos() {
    var lista = productos.listar();
    if (lista.isEmpty()) {
      System.out.println("No hay productos cargados.");
      return;
    }
    System.out.println("ID | Nombre | Precio | Stock");
    lista.forEach(p -> System.out.printf("%d | %s | %.2f | %d%n",
        p.getId(), p.getNombre(), p.getPrecio(), p.getStock()));
  }

  private void buscarActualizarProducto() {
    System.out.println("1) Buscar por ID  |  2) Buscar por nombre contiene");
    int modo = Inputs.leerEntero("Modo: ");
    Producto p = null;
    if (modo == 1) {
      int id = Inputs.leerEntero("ID: ");
      p = productos.buscarPorId(id);
    } else if (modo == 2) {
      String q = Inputs.leerTexto("Texto a buscar: ");
      var resultados = productos.buscarPorNombre(q);
      if (resultados.isEmpty()) {
        System.out.println("Sin coincidencias.");
        return;
      }
      resultados.forEach(System.out::println);
      int id = Inputs.leerEntero("Elija ID para actualizar (o 0 para salir): ");
      if (id == 0) return;
      p = productos.buscarPorId(id);
    }
    if (p == null) {
      System.out.println("Producto no encontrado.");
      return;
    }
    System.out.println("Encontrado: " + p);
    System.out.println("¿Qué desea actualizar? 1) Precio  2) Stock  0) Nada");
    int op = Inputs.leerEntero("Opción: ");
    switch (op) {
      case 1 -> {
        double nuevo = Inputs.leerDouble("Nuevo precio: ", v -> v > 0, "Debe ser > 0");
        productos.actualizarPrecio(p.getId(), nuevo);
        System.out.println("Precio actualizado.");
      }
      case 2 -> {
        int nuevo = Inputs.leerEntero("Nuevo stock: ", v -> v >= 0, "No puede ser negativo");
        productos.actualizarStock(p.getId(), nuevo);
        System.out.println("Stock actualizado.");
      }
      default -> System.out.println("Sin cambios.");
    }
  }

  private void eliminarProducto() {
    int id = Inputs.leerEntero("ID a eliminar: ");
    Producto p = productos.buscarPorId(id);
    if (p == null) {
      System.out.println("No encontrado.");
      return;
    }
    System.out.println("Eliminará: " + p);
    String conf = Inputs.leerTexto("¿Confirma? (s/n): ").toLowerCase();
    if (conf.startsWith("s")) {
      boolean ok = productos.eliminar(id);
      System.out.println(ok ? "Eliminado." : "No se pudo eliminar.");
    } else {
      System.out.println("Cancelado.");
    }
  }

  private void crearPedido() {
    if (productos.listar().isEmpty()) {
      System.out.println("No hay productos para pedir.");
      return;
    }
    List<LineaPedido> lineas = new ArrayList<>();
    int n = Inputs.leerEntero("¿Cuántos productos quiere agregar al pedido?: ",
        v -> v > 0, "Debe ser > 0");

    for (int i = 1; i <= n; i++) {
      listarProductos();
      int id = Inputs.leerEntero("ID del producto #" + i + ": ");
      Producto p = productos.buscarPorId(id);
      if (p == null) {
        System.out.println("ID inválido, repita esta línea.");
        i--;
        continue;
      }
      int cant = Inputs.leerEntero("Cantidad para '" + p.getNombre() + "': ",
          v -> v > 0, "Debe ser > 0");
      lineas.add(new LineaPedido(p, cant));
    }

    try {
      Pedido pedido = pedidos.prepararPedido(lineas); // valida stock y calcula total
      System.out.printf("Costo total: %.2f%n", pedido.total());
      String conf = Inputs.leerTexto("¿Confirmar pedido y descontar stock? (s/n): ").toLowerCase();
      if (conf.startsWith("s")) {
        pedidos.confirmarPedido(pedido);
        System.out.println("✅ Pedido confirmado. ID: " + pedido.getId());
      } else {
        System.out.println("Pedido cancelado (no se descuenta stock).");
      }
    } catch (StockInsuficienteException e) {
      System.out.println("❌ " + e.getMessage());
    }
  }

  private void listarPedidos() {
    var lista = pedidos.listar();
    if (lista.isEmpty()) {
      System.out.println("No hay pedidos.");
      return;
    }
    lista.forEach(p -> {
      System.out.printf("Pedido #%d  -  Total: %.2f  -  %s%n",
          p.getId(), p.total(), p.getFecha());
      p.getLineas().forEach(l -> System.out.printf("    %s x%d  [Sub: %.2f]%n",
          l.getProducto().getNombre(), l.getCantidad(), l.subtotal()));
    });
  }
}