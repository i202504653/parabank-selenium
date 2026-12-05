package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.parabank.ui.PanelPrincipalPage;

public class SaldoDeCuenta implements Question<Double> {

    private final String numeroCuenta;

    public SaldoDeCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public static Question<Double> numero(String numeroCuenta) {
        return new SaldoDeCuenta(numeroCuenta);
    }

    @Override
    public Double answeredBy(Actor actor) {
        String textoSaldo = Text.of(PanelPrincipalPage.saldoDeLaCuenta(numeroCuenta))
                .answeredBy(actor)
                .replace("$", "")
                .replace(",", "")
                .trim();
        return Double.parseDouble(textoSaldo);
    }
}