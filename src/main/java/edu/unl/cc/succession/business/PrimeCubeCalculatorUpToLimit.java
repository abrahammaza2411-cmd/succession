package edu.unl.cc.succession.business;

import java.math.BigInteger;

/**
 * Serie 2: primos al cubo hasta el límite N.
 * S = 1^3 + 3^3 + 5^3 + 7^3 + ... + N^3
 * @author INTEGRANTE_1, INTEGRANTE_2, INTEGRANTE_3, INTEGRANTE_4
 */
public class PrimeCubeCalculatorUpToLimit extends AbstractPrimeSeries<BigInteger> {

    public PrimeCubeCalculatorUpToLimit(int parameter) {
        super(parameter, Bound.UP_TO_LIMIT, BigInteger.ZERO, BigInteger::add);
    }

    @Override
    protected BigInteger termValue(int base, int position) {
        return BigInteger.valueOf(base).pow(3);
    }

    @Override
    protected String formatTerm(int base, int position) {
        return base + "^3";
    }

    @Override
    public String getName() {
        return "Serie de primos al cubo hasta el límite " + getParameter();
    }
}
