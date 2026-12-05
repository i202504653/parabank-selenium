package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.MENSAJE_CONFIRMACION;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.MENSAJE_ERROR;

public class MensajeRegistro {

    public static Question<String> deConfirmacion() {
        return Question.about("el mensaje de confirmación de registro")
                .answeredBy(actor -> MENSAJE_CONFIRMACION.resolveFor(actor).waitUntilVisible().getText().trim());
    }

    public static Question<String> deError() {
        return Question.about("el mensaje de error del formulario de registro")
                .answeredBy(actor -> MENSAJE_ERROR.resolveFor(actor).waitUntilVisible().getText().trim());
    }

    private MensajeRegistro() {
    }
}