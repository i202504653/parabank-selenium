package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.DataTableType;
import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParameterDefinitions {

    @ParameterType(".*")
    public Actor actor(String nombre) {
        return OnStage.theActorCalled(nombre);
    }

    @DataTableType
    public Cliente cliente(DataTable tabla) {
        Map<String, String> datos = extraerMapa(tabla);

        String usuario = datos.getOrDefault("usuario", "");
        if ("<aleatorio>".equalsIgnoreCase(usuario)) {
            usuario = DatosDePrueba.usuarioAleatorio();
            System.out.println(">> Usuario generado dinámicamente: " + usuario);
        }

        return new Cliente(
                datos.get("nombre"),
                datos.get("apellido"),
                datos.get("direccion"),
                datos.get("ciudad"),
                datos.get("estado"),
                datos.get("codigoPostal"),
                datos.get("telefono"),
                datos.get("ssn"),
                usuario,
                datos.get("clave"),
                datos.get("confirmacion")
        );
    }

    @DataTableType
    public Beneficiario beneficiario(DataTable tabla) {
        Map<String, String> datos = extraerMapa(tabla);

        return new Beneficiario(
                datos.get("nombre"),
                datos.get("direccion"),
                datos.get("ciudad"),
                datos.get("estado"),
                datos.get("codigoPostal"),
                datos.get("telefono"),
                datos.get("cuenta"),
                datos.get("verificarCuenta")
        );
    }

    private Map<String, String> extraerMapa(DataTable tabla) {
        Map<String, String> datos = new HashMap<>();
        List<List<String>> filas = tabla.cells();

        for (int i = 1; i < filas.size(); i++) {
            List<String> fila = filas.get(i);
            String clave = fila.get(0) == null ? "" : fila.get(0).trim();
            String valor = fila.get(1) == null ? "" : fila.get(1).trim();
            datos.put(clave, valor);
        }
        return datos;
    }
}