package pe.edu.cibertec.parabank.utils;

import pe.edu.cibertec.parabank.models.Cliente;
import java.util.concurrent.ThreadLocalRandom;

public class DatosDePrueba {

    public static String usuarioAleatorio() {
        int numero = ThreadLocalRandom.current().nextInt(100000, 999999);
        return "alumno" + numero;
    }

    public static Cliente clienteAleatorio() {
        String usuario = usuarioAleatorio();
        return new Cliente(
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
    }
}