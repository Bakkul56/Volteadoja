package volteadoja.logica;

import volteadoja.modelo.Carta;
import volteadoja.modelo.Heroe;
import volteadoja.modelo.Enemigo;

import java.util.List;
import volteadoja.modelo.Personaje;

/**
 * Gestiona la lógica del combate dentro del juego VolteaRoja.
 *
 * Esta clase establece la interacción entre el héroe y el
 * enemigo, permitiendo aplicar los efectos de las cartas,
 * ejecutar los turnos del enemigo y determinar las
 * condiciones de victoria o derrota.
 *
 * También permite mostrar el estado actual de los personajes
 * que participan en el combate.
 */
public class Combate {

    /**
     * Héroes controlados por el jugador durante el combate.
     */
    private List<Heroe> heroes;

    /**
     * Enemigos a los que se enfrenta el grupo durante el combate.
     */
    private List<Enemigo> enemigos;

    /**
     * Constructor de la clase Combate.
     *
     * Inicializa los grupos de personajes que participarán
     * en el enfrentamiento.
     *
     * @param heroes personajes controlados por el jugador.
     * @param enemigos personajes adversarios de los héroes.
     */
    public Combate(List<Heroe> heroes, List<Enemigo> enemigos) {
        this.heroes = heroes;
        this.enemigos = enemigos;
    }

    /**
     * Atajo para crear un combate de uno contra uno.
     *
     * Útil en las pruebas unitarias.
     *
     * @param heroe personaje controlado por el jugador.
     * @param enemigo personaje adversario del héroe.
     */
    public Combate(Heroe heroe, Enemigo enemigo) {
        this(List.of(heroe), List.of(enemigo));
    }

    /**
     * Obtiene los héroes que participan en el combate.
     *
     * @return lista de héroes.
     */
    public List<Heroe> getHeroes() {
        return heroes;
    }

    /**
     * Obtiene los enemigos que participan en el combate.
     *
     * @return lista de enemigos.
     */
    public List<Enemigo> getEnemigos() {
        return enemigos;
    }

    /**
     * Aplica el efecto de una carta durante el combate.
     *
     * El efecto se determina mediante el tipo de habilidad
     * asociado a la carta y su respectivo valor de poder.
     *
     * Los efectos disponibles son:
     *
     * <ul>
     *     <li>DANO: causa daño al enemigo.</li>
     *     <li>VENENO: causa daño directo al enemigo.</li>
     *     <li>CURACION: recupera la vida del héroe.</li>
     *     <li>ESCUDO: aumenta la defensa del héroe.</li>
     *     <li>DEBILIDAD: reduce el ataque del enemigo.</li>
     * </ul>
     *
     * Los efectos de escudo y debilidad utilizan la quinta
     * parte del poder de la carta mediante división entera.
     *
     * Si la habilidad no está implementada, se muestra
     * un mensaje informativo en la consola.
     *
     * @param carta carta cuyo efecto será aplicado.
     */
    public void aplicarEfecto(Carta carta, Personaje objetivo) {

        Heroe heroe = (objetivo instanceof Heroe h && h.estaVivo())
                ? h : primerVivo(heroes);
        Enemigo enemigo = (objetivo instanceof Enemigo e && e.estaVivo())
                ? e : primerVivo(enemigos);
        if (heroe == null || enemigo == null) return;
    	
        System.out.println("\nHabilidad activada: "
                + carta.getNombre());

        switch (carta.getEfecto()) {

            case "DANO":
            case "VENENO":

                System.out.println("La habilidad causa daño.");

                enemigo.recibirDanio(carta.getPoder());

                break;

            case "CURACION":

                System.out.println("El heroe recupera vida.");

                heroe.curar(carta.getPoder());

                break;

            case "ESCUDO":

                System.out.println("El heroe se protege.");

                heroe.aumentarDefensa(carta.getPoder() / 5);

                break;

            case "DEBILIDAD":

                System.out.println("El enemigo se debilita.");

                enemigo.reducirAtaque(carta.getPoder() / 5);

                break;

            default:

                System.out.println(
                    "Esta habilidad aun no esta implementada."
                );

                break;
        }
    }

    /**
     * Ejecuta el turno de los enemigos.
     *
     * Cada enemigo vivo ataca al primer héroe vivo.
     * El turno termina antes si todos los héroes
     * han sido derrotados.
     */
    public void turnoEnemigo() {
        System.out.println("\nTurno de los enemigos:");
        for (Enemigo enemigo : enemigos) {
            Heroe objetivo = primerVivo(heroes);
            if (objetivo == null) return;          // Si todos mueren
            if (!enemigo.estaVivo()) continue;
            System.out.println(enemigo.getNombre() + " ataca a " + objetivo.getNombre());
            objetivo.recibirDanio(enemigo.atacar());
        }
    }

    /**
     * Devuelve el primer personaje vivo de la lista.
     *
     * @param <T> tipo de personaje (Heroe o Enemigo).
     * @param lista personajes a revisar.
     * @return el primer personaje vivo, o null si todos murieron.
     */
    private <T extends Personaje> T primerVivo(List<T> lista) {
        for (T p : lista) {
            if (p.estaVivo()) return p;
        }
        return null;
    }

    public boolean victoria() { return primerVivo(enemigos) == null; }
    public boolean derrota()  { return primerVivo(heroes) == null; }

    /**
     * Muestra el estado actual del combate en la consola.
     *
     * Invoca los métodos correspondientes del héroe
     * y del enemigo para presentar la información
     * actualizada de ambos personajes.
     */
    public void mostrarEstado() {

        System.out.println("\n=== ESTADO DEL COMBATE ===");

        for (Heroe h : heroes) {
            h.mostrarEstado();
        }
        for (Enemigo e : enemigos) {
            e.mostrarEstado();
        }
    }
    
    
    
}