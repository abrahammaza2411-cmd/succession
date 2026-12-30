package edu.unl.cc;

import edu.unl.cc.succession.business.EvenNumberCalculatorUpToLimit;
import edu.unl.cc.succession.business.PrimeCubeCalculatorUpToLimit;
import edu.unl.cc.succession.business.PrimeCubeCalculatorWithTerms;
import edu.unl.cc.succession.model.Series;

import java.util.List;

/**
 * Prueba las series con valores fijos.
 * @author INTEGRANTE_1, INTEGRANTE_2, INTEGRANTE_3, INTEGRANTE_4
 */
public class Main {
    public static void main(String[] args) {
        List<Series<?>> seriesList = List.of(
                new EvenNumberCalculatorUpToLimit(10),
                new PrimeCubeCalculatorUpToLimit(13),
                new PrimeCubeCalculatorWithTerms(6));

        for (Series<?> series : seriesList) {
            Number result = series.calculate();
            System.out.println(series.getName());
            System.out.println(series.print());
            System.out.println("S = " + result);
            System.out.println();
        }
    }
}
