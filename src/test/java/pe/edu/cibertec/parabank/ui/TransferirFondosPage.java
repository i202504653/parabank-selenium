package pe.edu.cibertec.parabank.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class TransferirFondosPage {

    public static final Target CAMPO_MONTO = Target.the("campo Amount")
            .located(By.id("amount"));

    public static final Target SELECT_CUENTA_ORIGEN = Target.the("selector From Account")
            .located(By.id("fromAccountId"));

    public static final Target SELECT_CUENTA_DESTINO = Target.the("selector To Account")
            .located(By.id("toAccountId"));

    public static final Target BOTON_TRANSFERIR = Target.the("botón Transfer")
            .located(By.cssSelector("input[value='Transfer']"));

    public static final Target TITULO_RESULTADO = Target.the("título de resultado de transferencia")
            .located(By.cssSelector("#showResult h1.title"));

    public static final Target MONTO_TRANSFERIDO = Target.the("monto transferido en confirmación")
            .located(By.id("amountResult"));

    public static final Target CUENTA_ORIGEN_RESULTADO = Target.the("cuenta origen en confirmación")
            .located(By.id("fromAccountIdResult"));

    public static final Target CUENTA_DESTINO_RESULTADO = Target.the("cuenta destino en confirmación")
            .located(By.id("toAccountIdResult"));
}