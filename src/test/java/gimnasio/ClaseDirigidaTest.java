package gimnasio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ClaseDirigidaTest {

    private ClaseDirigida spinning;
    private Socio lucia;

    //Ejercicio 1

    @BeforeEach
    void prepararElGimnasio(){
        spinning = new ClaseDirigida("Spinning", 1);
        lucia = new Socio("S-001", "Lucía", true);
    }

    // Ejercicio 2

    @ParameterizedTest(name = "un aforo de {0} no vale")
    @ValueSource(ints = {0, -1, -5})
    @DisplayName("No se puede crear una clase con aforo no positivo")
    void aforoNoValidoLanzaExcepcion(int aforo) {
        assertThrows(IllegalArgumentException.class, ()-> new ClaseDirigida("Spinning", aforo));
    }

    // Ejercicio 3

    @ParameterizedTest(name = "aforo {0} con {1} inscritos deja {2} plazas")
    @CsvSource({
            "3, 0, 3",
            "3, 1, 2",
            "3, 3, 0",
            "5, 2, 3",
            "1, 1, 0",
            "7, 2, 5",
            "5, 1, 4"
    })
    @DisplayName("Las plazas libres son el aforo menos los inscritos")
    void plazasLibresSegunInscritos(int aforo, int inscritos, int plazasEsperadas) {
        ClaseDirigida clase = new ClaseDirigida("Yoga", aforo);
        for (int i = 1; i == inscritos; i ++) {
            clase.inscribir(new Socio("S-" + i, "Socio " + i, true));
        }
        assertEquals(plazasEsperadas, clase.plazasLibres());
    }

    // Ejercicio 4.1

    @ParameterizedTest(name = "el nombre [{0}] no vale")
    @ValueSource(strings = {"", " "})
    void nombreNoValidoLanzaExcepcion(String nombre) {
        assertThrows(IllegalArgumentException.class,
                () -> new ClaseDirigida(nombre, 10));
    }

    // Ejercicio 4.2

    @Test
    @DisplayName("El mensaje del aforo dice qué regla se ha roto")
    void mensajeDelAforoNoValido() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new ClaseDirigida("Spinning", 0));
        assertEquals("El aforo debe ser mayor que cero", ex.getMessage());
    }

    // Ejercicio 4.3

    @Test
    void conLosDosDatosMalAvisaDelNombre() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new ClaseDirigida("", 0));
        assertTrue(ex.getMessage().contains("nombre"));
    }

    // Ejercicio 4.5

    @ParameterizedTest(name = "nombre [{0}] y aforo {1} > mensaje sobre el {2}")
    @CsvSource({
            "Spinning, 0, aforo",
            "Spinning, -3, aforo",
            "'', 5, nombre",
            "' ', 5, nombre"
    })
    void cadaDatoNoValidoTieneSuMensaje(String nombre, int aforo, String fragmentoEsperado) {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new ClaseDirigida(nombre, aforo));
        assertTrue(ex.getMessage().contains(fragmentoEsperado),
                "El mensaje tendría que hablar del " + fragmentoEsperado
                        + ", y dice: " + ex.getMessage());
    }


}