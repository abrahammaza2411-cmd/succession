package edu.unl.cc.succession.business;

/**
 * Forma en que se detiene una serie.
 * @author Abraham Maza
 */
public enum Bound {
    /** Suma los términos cuya base no supera N. */
    UP_TO_LIMIT,
    /** Suma exactamente N términos. */
    NUMBER_OF_TERMS
}
