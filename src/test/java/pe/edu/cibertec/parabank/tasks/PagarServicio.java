package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.ui.PagoServiciosPage;
import pe.edu.cibertec.parabank.ui.PanelPrincipalPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class PagarServicio implements Task {

    private final Beneficiario beneficiario;
    private final String monto;
    private final String cuentaOrigen;

    public PagarServicio(Beneficiario beneficiario, String monto, String cuentaOrigen) {
        this.beneficiario = beneficiario;
        this.monto = monto;
        this.cuentaOrigen = cuentaOrigen;
    }

    public static Performable conDatos(Beneficiario beneficiario, String monto, String cuentaOrigen) {
        return instrumented(PagarServicio.class, beneficiario, monto, cuentaOrigen);
    }

    @Override
    @Step("{0} realiza el pago de $#monto desde la cuenta #cuentaOrigen")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PanelPrincipalPage.ENLACE_BILL_PAY),
                WaitUntil.the(PagoServiciosPage.CAMPO_NOMBRE_BENEFICIARIO, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(beneficiario.nombre()).into(PagoServiciosPage.CAMPO_NOMBRE_BENEFICIARIO),
                Enter.theValue(beneficiario.direccion()).into(PagoServiciosPage.CAMPO_DIRECCION),
                Enter.theValue(beneficiario.ciudad()).into(PagoServiciosPage.CAMPO_CIUDAD),
                Enter.theValue(beneficiario.estado()).into(PagoServiciosPage.CAMPO_ESTADO),
                Enter.theValue(beneficiario.codigoPostal()).into(PagoServiciosPage.CAMPO_CODIGO_POSTAL),
                Enter.theValue(beneficiario.telefono()).into(PagoServiciosPage.CAMPO_TELEFONO),
                Enter.theValue(beneficiario.cuenta()).into(PagoServiciosPage.CAMPO_CUENTA),
                Enter.theValue(beneficiario.verificarCuenta()).into(PagoServiciosPage.CAMPO_VERIFICAR_CUENTA),
                Enter.theValue(monto).into(PagoServiciosPage.CAMPO_MONTO),
                WaitUntil.the(PagoServiciosPage.SELECT_CUENTA_ORIGEN, isClickable()).forNoMoreThan(10).seconds(),
                SelectFromOptions.byVisibleText(cuentaOrigen).from(PagoServiciosPage.SELECT_CUENTA_ORIGEN),
                Click.on(PagoServiciosPage.BOTON_ENVIAR_PAGO)
        );
    }
}