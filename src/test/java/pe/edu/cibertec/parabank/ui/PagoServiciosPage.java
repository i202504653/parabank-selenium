package pe.edu.cibertec.parabank.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PagoServiciosPage {

    public static final Target CAMPO_NOMBRE_BENEFICIARIO = Target.the("campo Payee Name")
            .located(By.name("payee.name"));

    public static final Target CAMPO_DIRECCION = Target.the("campo Address")
            .located(By.name("payee.address.street"));

    public static final Target CAMPO_CIUDAD = Target.the("campo City")
            .located(By.name("payee.address.city"));

    public static final Target CAMPO_ESTADO = Target.the("campo State")
            .located(By.name("payee.address.state"));

    public static final Target CAMPO_CODIGO_POSTAL = Target.the("campo Zip Code")
            .located(By.name("payee.address.zipCode"));

    public static final Target CAMPO_TELEFONO = Target.the("campo Phone")
            .located(By.name("payee.phoneNumber"));

    public static final Target CAMPO_CUENTA = Target.the("campo Account")
            .located(By.name("payee.accountNumber"));

    public static final Target CAMPO_VERIFICAR_CUENTA = Target.the("campo Verify Account")
            .located(By.name("verifyAccount"));

    public static final Target CAMPO_MONTO = Target.the("campo Amount")
            .located(By.name("amount"));

    public static final Target SELECT_CUENTA_ORIGEN = Target.the("selector From Account")
            .located(By.name("fromAccountId"));

    public static final Target BOTON_ENVIAR_PAGO = Target.the("botón Send Payment")
            .located(By.cssSelector("input[value='Send Payment']"));

    public static final Target TITULO_COMPLETADO = Target.the("título Bill Payment Complete")
            .located(By.cssSelector("#billpayResult h1.title"));

    public static final Target MENSAJE_CONFIRMACION = Target.the("mensaje de confirmación de pago")
            .located(By.cssSelector("#billpayResult p"));

    public static Target mensajeDeError(String textoError) {
        return Target.the("mensaje de error '" + textoError + "'")
                .located(By.xpath("//*[normalize-space()='" + textoError + "']"));
    }
}