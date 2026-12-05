package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.ui.AbrirCuentaPage;
import pe.edu.cibertec.parabank.ui.PanelPrincipalPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AbrirCuenta implements Task {

    private final String tipoCuenta;

    public AbrirCuenta(String tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public static Performable deTipo(String tipoCuenta) {
        return instrumented(AbrirCuenta.class, tipoCuenta);
    }

    @Override
    @Step("{0} abre una nueva cuenta de tipo #tipoCuenta")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PanelPrincipalPage.ENLACE_OPEN_NEW_ACCOUNT),
                WaitUntil.the(AbrirCuentaPage.SELECT_TIPO_CUENTA, isVisible()).forNoMoreThan(10).seconds(),
                SelectFromOptions.byVisibleText(tipoCuenta).from(AbrirCuentaPage.SELECT_TIPO_CUENTA),
                WaitUntil.the(AbrirCuentaPage.SELECT_CUENTA_ORIGEN, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(AbrirCuentaPage.BOTON_ABRIR_CUENTA),
                WaitUntil.the(AbrirCuentaPage.TITULO_RESULTADO, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}