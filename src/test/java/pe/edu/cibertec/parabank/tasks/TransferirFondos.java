package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.ui.PanelPrincipalPage;
import pe.edu.cibertec.parabank.ui.TransferirFondosPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class TransferirFondos implements Task {

    private final String monto;
    private final String cuentaOrigen;
    private final String cuentaDestino;

    public TransferirFondos(String monto, String cuentaOrigen, String cuentaDestino) {
        this.monto = monto;
        this.cuentaOrigen = cuentaOrigen;
        this.cuentaDestino = cuentaDestino;
    }

    public static Performable montoEntreCuentas(String monto, String cuentaOrigen, String cuentaDestino) {
        return instrumented(TransferirFondos.class, monto, cuentaOrigen, cuentaDestino);
    }

    @Override
    @Step("{0} transfiere $#monto de la cuenta #cuentaOrigen a la cuenta #cuentaDestino")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PanelPrincipalPage.ENLACE_TRANSFER_FUNDS),
                WaitUntil.the(TransferirFondosPage.CAMPO_MONTO, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(monto).into(TransferirFondosPage.CAMPO_MONTO),
                WaitUntil.the(TransferirFondosPage.SELECT_CUENTA_ORIGEN, isClickable()).forNoMoreThan(10).seconds(),
                SelectFromOptions.byVisibleText(cuentaOrigen).from(TransferirFondosPage.SELECT_CUENTA_ORIGEN),
                SelectFromOptions.byVisibleText(cuentaDestino).from(TransferirFondosPage.SELECT_CUENTA_DESTINO),
                Click.on(TransferirFondosPage.BOTON_TRANSFERIR),
                WaitUntil.the(TransferirFondosPage.TITULO_RESULTADO, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}