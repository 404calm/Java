/*Atributos:
alumnos: ArrayList<Alumno> para almacenar los objetos de los alumnos.
asignaturas: ArrayList<Asignatura> para almacenar las asignaturas disponibles para todos los alumnos.
Métodos:
Métodos para gestionar alumnos: añadir, mostrar, eliminar.
Métodos para gestionar asignaturas: añadir, mostrar, eliminar.
Métodos para asignar y modificar notas de los alumnos en sus asignaturas.
Método para guardar los datos en un fichero binario usando serialización.
Método para cargar los datos desde un fichero binario.
 */

import java.io.Serializable;
import java.util.ArrayList;

public class GestorSistema implements Serializable {
    ArrayList<Alumno> listadoAlumnos;
    ArrayList<Asignatura> listadoAsignaturas;
    String fichero = "SistemaAlumnos.bin";

    public GestorSistema() {
        cargar();
    }
    public void anadirAlumno(Alumno alumno) throws ErrorInvalidoExcepcion {
        if (!listadoAlumnos.contains(alumno)) {
            listadoAlumnos.add(alumno);
        } else {
            throw new ErrorInvalidoExcepcion("El alumno ya existe.");
        }
    }
    public ArrayList mostrarAlumnos() throws ErrorInvalidoExcepcion {
        if (listadoAlumnos.isEmpty()) {
            throw new ErrorInvalidoExcepcion("No existe alumnos.");
        } else {
            for (Alumno a : listadoAlumnos) {
                System.out.println("Nombre: " + a.getAlumnoNombre() + "Curso: " + a.getAlumnoCurso());

            }
        }

    }

    public void eliminarAlumno() {

    }

    public void anadirAsignatura() {

    }

    public ArrayList mostrarAsignaturas() {

    }

    public void eliminarAsignatura() {

    }

    private void guardar() {

    }

    private void cargar() {

    }
}
