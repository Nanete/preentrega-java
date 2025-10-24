package com.techlab.util;

import java.util.Scanner;
import java.util.function.IntPredicate;
import java.util.function.DoublePredicate;

public final class Inputs {
  private static final Scanner SC = new Scanner(System.in);

  private Inputs() {}

  public static String leerTexto(String msg) {
    System.out.print(msg);
    return SC.nextLine().trim();
  }

  public static int leerEntero(String msg) {
    while (true) {
      try {
        System.out.print(msg);
        return Integer.parseInt(SC.nextLine().trim());
      } catch (NumberFormatException e) {
        System.out.println("Ingrese un entero válido.");
      }
    }
  }

  public static int leerEntero(String msg, IntPredicate ok, String error) {
    while (true) {
      int v = leerEntero(msg);
      if (ok.test(v)) return v;
      System.out.println(error);
    }
  }

  public static double leerDouble(String msg) {
    while (true) {
      try {
        System.out.print(msg);
        return Double.parseDouble(SC.nextLine().trim());
      } catch (NumberFormatException e) {
        System.out.println("Ingrese un número válido.");
      }
    }
  }

  public static double leerDouble(String msg, DoublePredicate ok, String error) {
    while (true) {
      double v = leerDouble(msg);
      if (ok.test(v)) return v;
      System.out.println(error);
    }
  }
}