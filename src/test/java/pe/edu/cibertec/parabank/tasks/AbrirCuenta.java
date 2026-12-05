package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pe.edu.cibertec.parabank.ui.AbrirCuentaPage;
import pe.edu.cibertec.parabank.ui.PanelPrincipalPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AbrirCuenta implements Task {

    private static final Target BOTON_ENVIAR_APERTURA = Target.the("botón Open New Account")
            .located(By.cssSelector("input.button[value='Open New Account']"));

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
        String valorTipo = "SAVINGS".equalsIgnoreCase(tipoCuenta) ? "1" : "0";

        actor.attemptsTo(
                Click.on(PanelPrincipalPage.ENLACE_ACCOUNTS_OVERVIEW),
                Click.on(PanelPrincipalPage.ENLACE_OPEN_NEW_ACCOUNT),
                WaitUntil.the(AbrirCuentaPage.SELECT_TIPO_CUENTA, isVisible()).forNoMoreThan(10).seconds(),
                WaitUntil.the(By.xpath("//select[@id='fromAccountId']/option[normalize-space()!='']"), isPresent())
                        .forNoMoreThan(15).seconds(),
                SelectFromOptions.byValue(valorTipo).from(AbrirCuentaPage.SELECT_TIPO_CUENTA),
                WaitUntil.the(BOTON_ENVIAR_APERTURA, isClickable()).forNoMoreThan(10).seconds()
        );

        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        WebElement boton = driver.findElement(By.cssSelector("input.button[value='Open New Account']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", boton);

        actor.attemptsTo(
                WaitUntil.the(AbrirCuentaPage.TITULO_RESULTADO, isVisible()).forNoMoreThan(20).seconds()
        );
    }
}