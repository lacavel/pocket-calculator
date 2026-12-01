package com.lacavel.calculator;

import com.lacavel.calculator.controller.CalculatorController;
import com.lacavel.calculator.view.CalculatorFrame;
import javax.swing.SwingUtilities;

/** Main class. */
public class Main {

  /**
   * Main method.
   *
   * @param args the command line arguments.
   */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
      new CalculatorController(new CalculatorFrame());
    });
  }
}
