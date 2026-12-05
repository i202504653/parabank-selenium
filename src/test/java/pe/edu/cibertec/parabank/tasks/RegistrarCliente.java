package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.interactions.EscribirSiHayValor;
import pe.edu.cibertec.parabank.models.Cliente;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.*;

public class RegistrarCliente {

    public static Performable conLosDatos(Cliente cliente) {
        return Task.where("{0} completa el formulario de registro",
                WaitUntil.the(CAMPO_NOMBRE, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                EscribirSiHayValor.en(CAMPO_NOMBRE, cliente.nombre()),
                EscribirSiHayValor.en(CAMPO_APELLIDO, cliente.apellido()),
                EscribirSiHayValor.en(CAMPO_DIRECCION, cliente.direccion()),
                EscribirSiHayValor.en(CAMPO_CIUDAD, cliente.ciudad()),
                EscribirSiHayValor.en(CAMPO_ESTADO, cliente.estado()),
                EscribirSiHayValor.en(CAMPO_CODIGO_POSTAL, cliente.codigoPostal()),
                EscribirSiHayValor.en(CAMPO_TELEFONO, cliente.telefono()),
                EscribirSiHayValor.en(CAMPO_SSN, cliente.ssn()),
                EscribirSiHayValor.en(CAMPO_USUARIO, cliente.usuario()),
                EscribirSiHayValor.en(CAMPO_CLAVE, cliente.clave()),
                EscribirSiHayValor.en(CAMPO_CONFIRMACION, cliente.confirmacion()),
                WaitUntil.the(BOTON_REGISTRAR, isClickable()).forNoMoreThan(Duration.ofSeconds(10)),
                Click.on(BOTON_REGISTRAR)
        );
    }

    private RegistrarCliente() {
    }
}