package edu.unl.cc.succession.business;

/**
 * Forma en que se detiene una serie.
 * @author INTEGRANTE_1, INTEGRANTE_2, INTEGRANTE_3, INTEGRANTE_4
 */
public enum Bound {
    /** Suma los términos cuya base no supera N. */
    UP_TO_LIMIT,
    /** Suma exactamente N términos. */
    NUMBER_OF_TERMS
}
