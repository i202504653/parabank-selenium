package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaRegistro {

    public static final Target CAMPO_NOMBRE = Target.the("campo First Name")
            .located(By.id("customer.firstName"));
    public static final Target CAMPO_APELLIDO = Target.the("campo Last Name")
            .located(By.id("customer.lastName"));
    public static final Target CAMPO_DIRECCION = Target.the("campo Address")
            .located(By.id("customer.address.street"));
    public static final Target CAMPO_CIUDAD = Target.the("campo City")
            .located(By.id("customer.address.city"));
    public static final Target CAMPO_ESTADO = Target.the("campo State")
            .located(By.id("customer.address.state"));
    public static final Target CAMPO_CODIGO_POSTAL = Target.the("campo Zip Code")
            .located(By.id("customer.address.zipCode"));
    public static final Target CAMPO_TELEFONO = Target.the("campo Phone")
            .located(By.id("customer.phoneNumber"));
    public static final Target CAMPO_SSN = Target.the("campo SSN")
            .located(By.id("customer.ssn"));
    public static final Target CAMPO_USUARIO = Target.the("campo Username")
            .located(By.id("customer.username"));
    public static final Target CAMPO_CLAVE = Target.the("campo Password")
            .located(By.id("customer.password"));
    public static final Target CAMPO_CONFIRMACION = Target.the("campo Confirm")
            .located(By.id("repeatedPassword"));

    public static final Target BOTON_REGISTRAR = Target.the("botón Register")
            .located(By.cssSelector("input[value='Register']"));

    public static final Target MENSAJE_CONFIRMACION = Target.the("mensaje de confirmación de registro")
            .located(By.cssSelector("#rightPanel p"));
    public static final Target MENSAJE_ERROR = Target.the("mensaje de validación del formulario")
            .located(By.cssSelector("span.error"));

    private PaginaRegistro() {
    }
}