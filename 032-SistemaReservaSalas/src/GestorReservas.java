import java.util.HashSet;
import java.util.Set;

public class GestorReservas {

    private final Sala[] salas;
    private final Set<String> estudiantesDentro = new HashSet<>();

    public GestorReservas(int numeroSalas, int capacidad) {
        salas = new Sala[numeroSalas];
        for (int i = 0; i < numeroSalas; i++) {
            salas[i] = new Sala(i + 1, capacidad);
        }
    }

    public int getNumeroSalas() {
        return salas.length;
    }

    public void reservar(String estudiante, int numeroSala) throws InterruptedException {
        registrarEntrada(estudiante);
        try {
            salas[numeroSala - 1].entrar(estudiante);
        } catch (InterruptedException e) {
            registrarSalida(estudiante);
            throw e;
        }
        mostrarEstado();
    }

    public void liberar(String estudiante, int numeroSala) {
        salas[numeroSala - 1].salir(estudiante);
        registrarSalida(estudiante);
        mostrarEstado();
    }

    private synchronized void registrarEntrada(String estudiante) {
        if (!estudiantesDentro.add(estudiante)) {
            throw new IllegalStateException(estudiante + " ya está en otra sala");
        }
    }

    private synchronized void registrarSalida(String estudiante) {
        estudiantesDentro.remove(estudiante);
    }

    public void mostrarEstado() {
        synchronized (salas[0]) {
            synchronized (salas[1]) {
                synchronized (salas[2]) {
                    StringBuilder estado = new StringBuilder("    [Estado]");
                    for (Sala sala : salas) {
                        estado.append(" Sala ").append(sala.getNumero())
                                .append(": ").append(sala.getOcupacion())
                                .append("/").append(sala.getCapacidad());
                    }
                    System.out.println(estado);
                }
            }
        }
    }
} 