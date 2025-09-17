import java.time.LocalDate;
import java.util.*;


// Herencia para demostrar "Herencia" en UML

    abstract class Persona {
        protected final int id;
        protected String nombre;

        protected Persona(int id, String nombre) {
            this.id = id;
            this.nombre = Objects.requireNonNull(nombre, "nombre");
        }

        public int getId() { return id; }
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = Objects.requireNonNull(nombre); }
    }


// Categoría (Juego 1:N Categoría)

    class Categoria {
        private final int idCategoria;
        private String nombre;

        public Categoria(int idCategoria, String nombre) {
            this.idCategoria = idCategoria;
            this.nombre = Objects.requireNonNull(nombre, "nombre");
        }

        public int getIdCategoria() { return idCategoria; }
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = Objects.requireNonNull(nombre); }
    }


// Juego (1:N con Categoría)

    class Juego {
        private final int idJuego;
        private String nombre;
        private final List<Categoria> categorias = new ArrayList<>(); // 1:N

        public Juego(int idJuego, String nombre) {
            this.idJuego = idJuego;
            this.nombre = Objects.requireNonNull(nombre, "nombre");
        }

        public int getIdJuego() { return idJuego; }
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = Objects.requireNonNull(nombre); }

        public List<Categoria> getCategorias() { return Collections.unmodifiableList(categorias); }
        public void agregarCategoria(Categoria c) {
            Objects.requireNonNull(c);
            if (!categorias.contains(c)) categorias.add(c);
        }
        public void quitarCategoria(Categoria c) { categorias.remove(c); }
    }


// Jugador (composición dentro de Equipo)

    class Jugador extends Persona {
        private int ranking;

        public Jugador(int idJugador, String nombreJugador, int ranking) {
            super(idJugador, nombreJugador);
            this.ranking = ranking;
        }

        public int getRanking() { return ranking; }
        public void setRanking(int ranking) { this.ranking = ranking; }
    }


// Árbitro

    class Arbitro extends Persona {
        private int experiencia; // años

        public Arbitro(int idArbitro, String nombre, int experiencia) {
            super(idArbitro, nombre);
            this.experiencia = experiencia;
        }

        public int getExperiencia() { return experiencia; }
        public void setExperiencia(int experiencia) { this.experiencia = experiencia; }
    }


// Equipo (1:N con Jugador, composición)

    class Equipo {
        private final int idEquipo;
        private String nombreEquipo;
        private final List<Jugador> jugadores = new ArrayList<>(); // 1:N

        public Equipo(int idEquipo, String nombreEquipo) {
            this.idEquipo = idEquipo;
            this.nombreEquipo = Objects.requireNonNull(nombreEquipo, "nombreEquipo");
        }

        public int getIdEquipo() { return idEquipo; }
        public String getNombreEquipo() { return nombreEquipo; }
        public void setNombreEquipo(String nombreEquipo) { this.nombreEquipo = Objects.requireNonNull(nombreEquipo); }

        public List<Jugador> getJugadores() { return Collections.unmodifiableList(jugadores); }
        public void agregarJugador(Jugador j) {
            Objects.requireNonNull(j);
            if (!jugadores.contains(j)) jugadores.add(j);
        }
        public void quitarJugador(Jugador j) { jugadores.remove(j); }
    }


// Partida (compuesta por Torneo; asociación con Juego y Árbitro)
// Enforzamos exactamente 2 equipos por partida.

    class Partida {
        private final int idPartida;
        private LocalDate fecha;
        private String resultado;          // libre: "2-1", "Win Team A", etc.
        private Juego juego;               // N:1
        private Arbitro arbitro;           // N:1
        private final List<Equipo> equipos = new ArrayList<>(2); // exactamente 2

        // Paquete-protegido para reforzar "composición": se crea desde Torneo
        Partida(int idPartida, LocalDate fecha, Juego juego, Arbitro arbitro, Equipo equipoA, Equipo equipoB) {
            this.idPartida = idPartida;
            this.fecha = Objects.requireNonNull(fecha, "fecha");
            setJuego(juego);
            setArbitro(arbitro);
            agregarEquipo(equipoA);
            agregarEquipo(equipoB);
        }

        public int getIdPartida() { return idPartida; }
        public LocalDate getFecha() { return fecha; }
        public void setFecha(LocalDate fecha) { this.fecha = Objects.requireNonNull(fecha); }

        public String getResultado() { return resultado; }
        public void setResultado(String resultado) { this.resultado = resultado; }

        public Juego getJuego() { return juego; }
        public void setJuego(Juego juego) { this.juego = Objects.requireNonNull(juego); }

        public Arbitro getArbitro() { return arbitro; }
        public void setArbitro(Arbitro arbitro) { this.arbitro = Objects.requireNonNull(arbitro); }

        public List<Equipo> getEquipos() { return Collections.unmodifiableList(equipos); }

        private void agregarEquipo(Equipo e) {
            Objects.requireNonNull(e);
            if (equipos.size() >= 2) throw new IllegalStateException("Una partida debe tener exactamente 2 equipos.");
            if (!equipos.contains(e)) equipos.add(e);
        }
    }


// Torneo (1:N composición con Partida; agregación con Equipo participantes)

    class Torneo {
        private final int idTorneo;
        private String nombre;
        private LocalDate fechaInicio;
        private LocalDate fechaFin;

        // Composición: Partidas “viven” dentro del Torneo
        private final List<Partida> partidas = new ArrayList<>(); // 1:N

        // Agregación: equipos participantes (no se destruyen al eliminar el Torneo)
        private final Set<Equipo> equiposParticipantes = new LinkedHashSet<>(); // N:M (respecto a “otros torneos”)

        public Torneo(int idTorneo, String nombre, LocalDate fechaInicio, LocalDate fechaFin) {
            this.idTorneo = idTorneo;
            this.nombre = Objects.requireNonNull(nombre, "nombre");
            this.fechaInicio = Objects.requireNonNull(fechaInicio, "fechaInicio");
            this.fechaFin = Objects.requireNonNull(fechaFin, "fechaFin");
            if (fechaFin.isBefore(fechaInicio)) throw new IllegalArgumentException("fechaFin no puede ser anterior a fechaInicio.");
        }

        public int getIdTorneo() { return idTorneo; }
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = Objects.requireNonNull(nombre); }

        public LocalDate getFechaInicio() { return fechaInicio; }
        public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = Objects.requireNonNull(fechaInicio); }

        public LocalDate getFechaFin() { return fechaFin; }
        public void setFechaFin(LocalDate fechaFin) {
            this.fechaFin = Objects.requireNonNull(fechaFin);
            if (this.fechaFin.isBefore(this.fechaInicio)) throw new IllegalArgumentException("fechaFin < fechaInicio");
        }

        // Agregación Torneo–Equipo (N:M en general, pero aquí mantenemos el lado del Torneo)
        public Set<Equipo> getEquiposParticipantes() { return Collections.unmodifiableSet(equiposParticipantes); }
        public void registrarEquipo(Equipo equipo) { equiposParticipantes.add(Objects.requireNonNull(equipo)); }
        public void removerEquipo(Equipo equipo) { equiposParticipantes.remove(equipo); }

        // Composición: fábrica de Partidas (enforce 2 equipos, N:1 Juego, N:1 Árbitro)
        public Partida crearPartida(int idPartida, LocalDate fecha, Juego juego, Arbitro arbitro, Equipo equipoA, Equipo equipoB) {
            Objects.requireNonNull(equipoA); Objects.requireNonNull(equipoB);
            if (equipoA.equals(equipoB)) throw new IllegalArgumentException("Los equipos deben ser distintos.");
            // Garantiza que los equipos existan en el torneo (útil para defensa de modelo)
            registrarEquipo(equipoA);
            registrarEquipo(equipoB);
            Partida p = new Partida(idPartida, fecha, juego, arbitro, equipoA, equipoB);
            partidas.add(p);
            return p;
        }

        public List<Partida> getPartidas() { return Collections.unmodifiableList(partidas); }

        // “Eliminar” una partida del Torneo (rompe la composición de ese elemento)
        public void eliminarPartida(Partida p) { partidas.remove(p); }
    }

