package pe.edu.cibertec.parabank.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PanelPrincipalPage {

    public static final Target ENLACE_ACCOUNTS_OVERVIEW = Target.the("enlace Accounts Overview")
            .located(By.linkText("Accounts Overview"));

    public static final Target ENLACE_OPEN_NEW_ACCOUNT = Target.the("enlace Open New Account")
            .located(By.linkText("Open New Account"));

    public static final Target ENLACE_TRANSFER_FUNDS = Target.the("enlace Transfer Funds")
            .located(By.linkText("Transfer Funds"));

    public static final Target PRIMER_NUMERO_CUENTA = Target.the("primer número de cuenta en el resumen")
            .located(By.cssSelector("#accountTable tbody tr:first-child td:first-child a"));

    public static Target saldoDeLaCuenta(String numeroCuenta) {
        return Target.the("saldo de la cuenta " + numeroCuenta)
                .located(By.xpath("//table[@id='accountTable']//a[normalize-space()='" + numeroCuenta + "']/ancestor::tr/td[2]"));
    }

    public static final Target ENLACE_BILL_PAY = Target.the("enlace Bill Pay")
            .located(By.linkText("Bill Pay"));
}