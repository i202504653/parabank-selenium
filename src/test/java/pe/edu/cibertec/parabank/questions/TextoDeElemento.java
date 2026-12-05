package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

public class TextoDeElemento implements Question<String> {

    private final Target elemento;

    public TextoDeElemento(Target elemento) {
        this.elemento = elemento;
    }

    public static Question<String> en(Target elemento) {
        return new TextoDeElemento(elemento);
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(elemento).answeredBy(actor).trim();
    }
}