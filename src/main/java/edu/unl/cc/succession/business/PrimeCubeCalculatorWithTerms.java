package edu.unl.cc.succession.business;

import java.math.BigInteger;

/**
 * Serie 3: primos al cubo hasta N términos.
 * S = 1^3 + 3^3 + 5^3 + 7^3 + ...
 * @author INTEGRANTE_1
 */
public class PrimeCubeCalculatorWithTerms extends AbstractPrimeSeries<BigInteger> {

    public PrimeCubeCalculatorWithTerms(int parameter) {
        super(parameter, Bound.NUMBER_OF_TERMS, BigInteger.ZERO, BigInteger::add);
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
        return "Serie de primos al cubo, términos: " + getParameter();
    }
}
