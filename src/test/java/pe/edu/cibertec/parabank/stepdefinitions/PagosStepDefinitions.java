package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.questions.TextoDeElemento;
import pe.edu.cibertec.parabank.tasks.PagarServicio;
import pe.edu.cibertec.parabank.ui.PagoServiciosPage;
import pe.edu.cibertec.parabank.ui.PanelPrincipalPage;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.equalTo;

public class PagosStepDefinitions {

    @When("realiza el pago de {string} dólares desde su cuenta principal al beneficiario:")
    public void realizaElPagoDeDolaresDesdeSuCuentaPrincipalAlBeneficiario(String monto, Beneficiario beneficiario) {
        Actor actor = theActorInTheSpotlight();

        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        if (cuentaPrincipal == null) {
            actor.attemptsTo(
                    Click.on(PanelPrincipalPage.ENLACE_ACCOUNTS_OVERVIEW),
                    WaitUntil.the(PanelPrincipalPage.PRIMER_NUMERO_CUENTA, isVisible()).forNoMoreThan(10).seconds()
            );
            cuentaPrincipal = TextoDeElemento.en(PanelPrincipalPage.PRIMER_NUMERO_CUENTA).answeredBy(actor);
            actor.remember(ClavesMemoria.CUENTA_PRINCIPAL, cuentaPrincipal);
        }

        actor.attemptsTo(
                PagarServicio.conDatos(beneficiario, monto, cuentaPrincipal)
        );
    }

    @Then("debería ver el título de pago {string}")
    public void deberiaVerElTituloDePago(String tituloEsperado) {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(
                WaitUntil.the(PagoServiciosPage.TITULO_COMPLETADO, isVisible()).forNoMoreThan(10).seconds()
        );
        actor.should(
                seeThat("el título de confirmación del pago",
                        TextoDeElemento.en(PagoServiciosPage.TITULO_COMPLETADO),
                        equalTo(tituloEsperado))
        );
    }

    @And("debería ver el detalle de pago exitoso para {string} por el monto {string}")
    public void deberiaVerElDetalleDePagoExitoso(String beneficiario, String montoFormateado) {
        Actor actor = theActorInTheSpotlight();
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        String mensajeEsperado = String.format(
                "Bill Payment to %s in the amount of $%s from account %s was successful.",
                beneficiario, montoFormateado, cuentaPrincipal
        );

        actor.should(
                seeThat("el mensaje de detalle de pago",
                        TextoDeElemento.en(PagoServiciosPage.MENSAJE_CONFIRMACION),
                        equalTo(mensajeEsperado))
        );
    }

    @Then("debería ver el error de pago {string}")
    public void deberiaVerElErrorDePago(String mensajeErrorEsperado) {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(
                WaitUntil.the(PagoServiciosPage.mensajeDeError(mensajeErrorEsperado), isVisible())
                        .forNoMoreThan(10).seconds()
        );
        actor.should(
                seeThat("el mensaje de error en verificación de cuenta",
                        TextoDeElemento.en(PagoServiciosPage.mensajeDeError(mensajeErrorEsperado)),
                        equalTo(mensajeErrorEsperado))
        );
    }
}