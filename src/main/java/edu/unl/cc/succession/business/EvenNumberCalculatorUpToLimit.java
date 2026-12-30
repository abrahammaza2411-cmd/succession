package edu.unl.cc.succession.business;

import java.math.BigInteger;

/**
 * Serie 1: números pares hasta el límite N.
 * S = 2 + 4 + 6 + 8 + ... N
 * @author wduck (Wilman Chamba Z.)
 * @author INTEGRANTE_1, INTEGRANTE_2, INTEGRANTE_3, INTEGRANTE_4
 */
public class EvenNumberCalculatorUpToLimit extends AbstractSeries<BigInteger> {

    private static final int FIRST_EVEN = 2;

    public EvenNumberCalculatorUpToLimit(int limit) {
        super(FIRST_EVEN, limit, Bound.UP_TO_LIMIT, BigInteger.ZERO, BigInteger::add);
    }

    @Override
    public Integer nextTerm(Integer current) {
        return current + 2;
    }

    @Override
    protected BigInteger termValue(int base, int position) {
        return BigInteger.valueOf(base);
    }

    @Override
    protected String formatTerm(int base, int position) {
        return String.valueOf(base);
    }

    @Override
    public String getName() {
        return "Serie de números pares hasta el límite " + getParameter();
    }
}
