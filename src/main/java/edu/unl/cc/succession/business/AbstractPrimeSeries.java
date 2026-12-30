package edu.unl.cc.succession.business;

import java.util.function.BinaryOperator;

/**
 * Series cuya base recorre 1, 3, 5, 7, 11, 13... tal como aparece en la guía
 * (las series 2 a 9 no incluyen el 2).
 *
 * @param <U> tipo del resultado
 * @author Abraham Maza
 */
public abstract class AbstractPrimeSeries<U extends Number> extends AbstractSeries<U> {

    private static final int FIRST_TERM = 1;
    private static final int FIRST_ODD_PRIME = 3;

    protected AbstractPrimeSeries(int parameter, Bound bound, U zero, BinaryOperator<U> adder) {
        super(FIRST_TERM, parameter, bound, zero, adder);
    }

    @Override
    public Integer nextTerm(Integer current) {
        return nextBase(current);
    }

    /** Siguiente base de la sucesión 1, 3, 5, 7, 11... */
    static int nextBase(int current) {
        return current < FIRST_ODD_PRIME
                ? FIRST_ODD_PRIME
                : Math.toIntExact(PrimeNumberUtility.siguientePrimo(current));
    }
}
