import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Juego y categorías
        Juego cs2 = new Juego(1, "Counter-Strike 2");
        cs2.agregarCategoria(new Categoria(10, "FPS"));
        cs2.agregarCategoria(new Categoria(11, "Competitivo"));

        // Árbitro
        Arbitro arbitro = new Arbitro(1000, "María Rivas", 7);

        // Equipos y jugadores
        Equipo alpha = new Equipo(200, "Team Alpha");
        alpha.agregarJugador(new Jugador(1001, "Jugador1", 2100));
        alpha.agregarJugador(new Jugador(1002, "Jugador2", 1980));

        Equipo beta = new Equipo(201, "Team Beta");
        beta.agregarJugador(new Jugador(1003, "Jugador3", 2050));
        beta.agregarJugador(new Jugador(1004, "Jugador4", 1900));

        // Torneo
        Torneo torneo = new Torneo(
                300, "Open Managua",
                LocalDate.of(2025, 10, 1),
                LocalDate.of(2025, 10, 5)
        );
        torneo.registrarEquipo(alpha);
        torneo.registrarEquipo(beta);

        // Crear partida
        Partida partida1 = torneo.crearPartida(
                400, LocalDate.of(2025, 10, 2),
                cs2, arbitro, alpha, beta
        );
        partida1.setResultado("16 - 12");

        // Mostrar resumen del torneo
        System.out.println("🏆 Torneo: " + torneo.getNombre());
        System.out.println("📅 Fechas: " + torneo.getFechaInicio() + " a " + torneo.getFechaFin());
        System.out.println("\nEquipos participantes:");
        for (Equipo eq : torneo.getEquiposParticipantes()) {
            System.out.println(" - " + eq.getNombreEquipo());
            for (Jugador j : eq.getJugadores()) {
                System.out.println("    * " + j.getNombre() + " (Ranking: " + j.getRanking() + ")");
            }
        }

        // Mostrar partidas
        System.out.println("\nPartidas del torneo:");
        for (Partida p : torneo.getPartidas()) {
            System.out.println("Partida " + p.getIdPartida() +
                    " | Juego: " + p.getJuego().getNombre() +
                    " | Árbitro: " + p.getArbitro().getNombre() +
                    " | Resultado: " + p.getResultado());
        }
    }
}