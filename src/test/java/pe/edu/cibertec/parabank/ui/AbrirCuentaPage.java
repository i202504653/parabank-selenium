package pe.edu.cibertec.parabank.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class AbrirCuentaPage {

    public static final Target SELECT_TIPO_CUENTA = Target.the("selector de tipo de cuenta")
            .located(By.id("type"));

    public static final Target SELECT_CUENTA_ORIGEN = Target.the("selector de cuenta origen")
            .located(By.id("fromAccountId"));

    public static final Target BOTON_ABRIR_CUENTA = Target.the("botón Open New Account")
            .located(By.cssSelector("input[value='Open New Account']"));

    public static final Target TITULO_RESULTADO = Target.the("título de resultado de apertura")
            .located(By.cssSelector("#openAccountResult h1.title"));

    public static final Target NUEVO_NUMERO_CUENTA = Target.the("número de la nueva cuenta creada")
            .located(By.id("newAccountId"));

    public static final Target OPCION_CUENTA_ORIGEN_CARGADA = Target.the("opción de cuenta origen cargada")
            .located(By.xpath("//select[@id='fromAccountId']/option[normalize-space()!='']"));
}