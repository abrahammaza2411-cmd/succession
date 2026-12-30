package edu.unl.cc.succession.model;

/**
 * Contrato de la API local.
 * @author wduck (Wilman Chamba Z.)
 * @author INTEGRANTE_1, INTEGRANTE_2, INTEGRANTE_3, INTEGRANTE_4
 */
public interface Successionable<T extends Number, U extends Number>{

    /**
     * Calculate the result. The main method in the succession
     * @return Number of the result calculate
     */
    U calculate();

    /**
     * Generate the next term in the succession from current term.
     * @param current
     * @return Number the next term
     */
    T nextTerm(T current);

    /**
     * The succesionable name
     * @return name
     */
    String getName();
}
