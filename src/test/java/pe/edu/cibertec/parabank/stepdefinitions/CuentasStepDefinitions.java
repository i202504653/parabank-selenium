package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.questions.SaldoDeCuenta;
import pe.edu.cibertec.parabank.questions.TextoDeElemento;
import pe.edu.cibertec.parabank.tasks.AbrirCuenta;
import pe.edu.cibertec.parabank.tasks.TransferirFondos;
import pe.edu.cibertec.parabank.ui.AbrirCuentaPage;
import pe.edu.cibertec.parabank.ui.PanelPrincipalPage;
import pe.edu.cibertec.parabank.ui.TransferirFondosPage;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.closeTo;
import static org.hamcrest.Matchers.equalTo;

public class CuentasStepDefinitions {

    @When("abre una nueva cuenta de tipo {string}")
    public void abreUnaNuevaCuentaDeTipo(String tipoCuenta) {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(
                AbrirCuenta.deTipo(tipoCuenta)
        );
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensajeEsperado) {
        Actor actor = theActorInTheSpotlight();

        if ("Account Opened!".equals(mensajeEsperado)) {
            actor.should(
                    seeThat("el título de apertura de cuenta",
                            TextoDeElemento.en(AbrirCuentaPage.TITULO_RESULTADO),
                            equalTo(mensajeEsperado))
            );

            String nuevaCuenta = TextoDeElemento.en(AbrirCuentaPage.NUEVO_NUMERO_CUENTA).answeredBy(actor);
            actor.remember(ClavesMemoria.NUEVA_CUENTA, nuevaCuenta);

            actor.attemptsTo(
                    Click.on(PanelPrincipalPage.ENLACE_ACCOUNTS_OVERVIEW),
                    WaitUntil.the(PanelPrincipalPage.saldoDeLaCuenta(nuevaCuenta), isVisible()).forNoMoreThan(10).seconds()
            );
            Double saldoInicial = SaldoDeCuenta.numero(nuevaCuenta).answeredBy(actor);
            actor.remember(ClavesMemoria.SALDO_INICIAL_NUEVA_CUENTA, saldoInicial);

        } else if ("Transfer Complete!".equals(mensajeEsperado)) {
            actor.should(
                    seeThat("el título de transferencia",
                            TextoDeElemento.en(TransferirFondosPage.TITULO_RESULTADO),
                            equalTo(mensajeEsperado))
            );
        }
    }

    @When("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transfiereDolaresDeSuCuentaPrincipalALaNuevaCuenta(String monto) {
        Actor actor = theActorInTheSpotlight();

        // Si cuentaPrincipal no estaba guardada por el Given de RegistroStepDefinitions, la leemos en el momento
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        if (cuentaPrincipal == null) {
            actor.attemptsTo(
                    Click.on(PanelPrincipalPage.ENLACE_ACCOUNTS_OVERVIEW),
                    WaitUntil.the(PanelPrincipalPage.PRIMER_NUMERO_CUENTA, isVisible()).forNoMoreThan(10).seconds()
            );
            cuentaPrincipal = TextoDeElemento.en(PanelPrincipalPage.PRIMER_NUMERO_CUENTA).answeredBy(actor);
            actor.remember(ClavesMemoria.CUENTA_PRINCIPAL, cuentaPrincipal);
        }

        String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);

        actor.attemptsTo(
                TransferirFondos.montoEntreCuentas(monto, cuentaPrincipal, nuevaCuenta)
        );
    }

    @And("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void deberiaVerQueSeTransfirieronDeSuCuentaPrincipalALaNuevaCuenta(String montoFormateado) {
        Actor actor = theActorInTheSpotlight();
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);

        actor.should(
                seeThat("el monto transferido",
                        TextoDeElemento.en(TransferirFondosPage.MONTO_TRANSFERIDO),
                        equalTo(montoFormateado)),
                seeThat("la cuenta origen",
                        TextoDeElemento.en(TransferirFondosPage.CUENTA_ORIGEN_RESULTADO),
                        equalTo(cuentaPrincipal)),
                seeThat("la cuenta destino",
                        TextoDeElemento.en(TransferirFondosPage.CUENTA_DESTINO_RESULTADO),
                        equalTo(nuevaCuenta))
        );
    }

    @And("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void elSaldoDeLaNuevaCuentaEnElResumenDeCuentasDeberiaAumentarEn(String incrementoFormateado) {
        Actor actor = theActorInTheSpotlight();
        String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);
        Double saldoInicial = actor.recall(ClavesMemoria.SALDO_INICIAL_NUEVA_CUENTA);

        double incremento = Double.parseDouble(incrementoFormateado.replace("$", "").replace(",", "").trim());
        double saldoEsperado = saldoInicial + incremento;

        actor.attemptsTo(
                Click.on(PanelPrincipalPage.ENLACE_ACCOUNTS_OVERVIEW),
                WaitUntil.the(PanelPrincipalPage.saldoDeLaCuenta(nuevaCuenta), isVisible()).forNoMoreThan(10).seconds()
        );

        actor.should(
                seeThat("el saldo actualizado de la nueva cuenta",
                        SaldoDeCuenta.numero(nuevaCuenta),
                        closeTo(saldoEsperado, 0.01))
        );
    }
}