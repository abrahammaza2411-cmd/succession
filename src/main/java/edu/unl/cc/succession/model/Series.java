package edu.unl.cc.succession.model;

/**
 * API local del proyecto: una serie que se calcula y se imprime.
 * Hereda de dos interfaces (herencia múltiple de tipo).
 *
 * @param <U> tipo del resultado de la suma
 * @author INTEGRANTE_1, INTEGRANTE_2, INTEGRANTE_3, INTEGRANTE_4
 */
public interface Series<U extends Number> extends Successionable<Integer, U>, Printable {
}
