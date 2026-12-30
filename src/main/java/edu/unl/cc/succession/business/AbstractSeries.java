package edu.unl.cc.succession.business;

import edu.unl.cc.succession.model.Series;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BinaryOperator;

/**
 * Recorrido común de todas las series. Cada subclase define solo
 * cómo es su término y cuál es el siguiente.
 *
 * @param <U> tipo del resultado
 * @author INTEGRANTE_1, INTEGRANTE_2, INTEGRANTE_3, INTEGRANTE_4
 */
public abstract class AbstractSeries<U extends Number> implements Series<U> {

    /** Tope de N para que los resultados sigan siendo manejables. */
    public static final int MAX_PARAMETER = 500;

    private final int firstTerm;
    private final int parameter;
    private final Bound bound;
    private final U zero;
    private final BinaryOperator<U> adder;
    private final List<String> printableTerms = new ArrayList<>();

    protected AbstractSeries(int firstTerm, int parameter, Bound bound, U zero, BinaryOperator<U> adder) {
        if (parameter < 1 || parameter > MAX_PARAMETER) {
            throw new IllegalArgumentException("N debe estar entre 1 y " + MAX_PARAMETER);
        }
        this.firstTerm = firstTerm;
        this.parameter = parameter;
        this.bound = bound;
        this.zero = zero;
        this.adder = adder;
    }

    @Override
    public final U calculate() {
        printableTerms.clear();
        U result = zero;
        int term = firstTerm;
        int position = 1;
        while (isWithinBound(term, position)) {
            result = adder.apply(result, termValue(term, position));
            printableTerms.add(formatTerm(term, position));
            term = nextTerm(term);
            position++;
        }
        return result;
    }

    private boolean isWithinBound(int term, int position) {
        return bound == Bound.UP_TO_LIMIT ? term <= parameter : position <= parameter;
    }

    /** Valor que se suma para la base indicada en la posición indicada (desde 1). */
    protected abstract U termValue(int base, int position);

    /** Texto del término, por ejemplo 3^3. */
    protected abstract String formatTerm(int base, int position);

    protected final int getParameter() {
        return parameter;
    }

    @Override
    public String print() {
        return "S = " + String.join(" + ", printableTerms);
    }
}
