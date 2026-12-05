package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.ElTitulo;
import pe.edu.cibertec.parabank.questions.MensajeRegistro;
import pe.edu.cibertec.parabank.tasks.AbrirParaBank;
import pe.edu.cibertec.parabank.tasks.IrAlRegistro;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class RegistroStepDefinitions {

    private String usuarioRegistrado;

    @When("completa el formulario de registro con los siguientes datos:")
    public void completaElFormularioDeRegistro(Cliente cliente) {
        this.usuarioRegistrado = cliente.usuario();
        theActorInTheSpotlight().attemptsTo(
                RegistrarCliente.conLosDatos(cliente)
        );
    }

    @Then("debería ver el título de bienvenida del usuario registrado")
    public void deberiaVerElTituloDeBienvenida() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTitulo.deLaPagina()).isEqualTo("Welcome " + usuarioRegistrado)
        );
    }

    @And("debería ver el mensaje de confirmación {string}")
    public void deberiaVerElMensajeDeConfirmacion(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeRegistro.deConfirmacion()).isEqualTo(mensajeEsperado)
        );
    }

    @Then("debería ver el mensaje de validación {string}")
    public void deberiaVerElMensajeDeValidacion(String mensajeError) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeRegistro.deError()).isEqualTo(mensajeError)
        );
    }

    @Given("que {actor} es un cliente registrado en ParaBank")
    public void esUnClienteRegistradoEnParaBank(Actor actor) {
        String usuario = DatosDePrueba.usuarioAleatorio();
        System.out.println(">> Cliente registrado en Background: " + usuario);

        Cliente clienteNuevo = new Cliente(
                "Ana",
                "Torres",
                "Av. Javier Prado 123",
                "Lima",
                "Lima",
                "15001",
                "987654321",
                "123-45-6789",
                usuario,
                "Clave123*",
                "Clave123*"
        );

        actor.wasAbleTo(
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal(),
                RegistrarCliente.conLosDatos(clienteNuevo)
        );
    }
}