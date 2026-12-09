package com.ex1universidad;
//import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/*3. Estudiantes de Universidad
Crea un programa de gestión que usando conexión a bases de datos permita:

Base de datos "universidad"
Tablas: "estudiantes" y "cursos" con relación muchos a muchos
Funcionalidades a implementar:
Matricular estudiantes en cursos
Registrar calificaciones
Calcular promedios por estudiante
Generar lista de estudiantes por curso
Mostrar historial académico completo */

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static GestorDatos nuevaConexion = new GestorDatos();
    public static void main(String[] args) {
        
        GestorDatos.openConnection();
        menu();
    }

    // METODOS PROPIOS DEL MAIN
    private static void clearSlate() {
        System.out.print("\033[H\033[2J");
    }

    /*private void esperaIntro() {
        System.out.println("\n[Pulse intro para continuar]");
        sc.nextLine();
    }*/

    private static void menu() {
        int opc;
        do {
            clearSlate();
            System.out.println("===== UNIVERSIDAD =====\n");
            System.out.println("1.- MATRICULAR ESTUDIANTES\r\n" + //
                    "2.- REGISTRAR CALIFICACIONES\r\n" + //
                    "3.- CALCULAR PROMEDIOS\r\n" + //
                    "4.- LISTADO DE ESTUDIANTES POR CURSO\r\n" + //
                    "5.- MOSTRAR HISTORIAL COMPLETO\r\n" + //
                    "0.- Salir");
            System.out.print("\t Seleccione opción: ");
            opc = Integer.parseInt(sc.nextLine());
            switch (opc) {
                case 1:
                    String matricula = GestorDatos.siguienteMatricula();
                    String nombre = null;
                    String apellido = null;
                    String email = null;
                    String telefono = null;
                    LocalDate fecha_nac = null;
                    String fechaString = "1995-06-02";
                    int activo = 1;
                    System.out.println("1.- MATRICULAR ESTUDIANTES");
                    System.out.println("Ingresa el nuevo nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Ingresa el nuevo apellido: ");
                    apellido = sc.nextLine();
                    System.out.println("Ingresa el nuevo email: ");
                    email = sc.nextLine();
                    System.out.println("Ingresa el nuevo fecha de nacimiento: EN PROD.");
                    fechaString = sc.nextLine();
                    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    fecha_nac = LocalDate.parse(fechaString, formato);
                    System.out.println("Ingresa el nuevo telefono: ");
                    telefono = sc.nextLine();
                    nuevaConexion.addEstudiante(matricula, nombre, apellido, email, java.sql.Date.valueOf(fecha_nac), telefono, activo);
                        break;
                case 2:
                    System.out.println("2.- REGISTRAR CALIFICACIONES");
                    int estudiante_id = 0;
                    int curso_id = 0;
                    double parcial1 = 0;
                    double parcial2 = 0;
                    double parcial3 = 0;
                    double final_exam = 0;
                    System.out.println("2.- REGISTRAR CALIFICACIONES");
                    System.out.println("Ingresa el ID del Estudiante: ");
                    estudiante_id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Ingresa el ID del Curso: ");
                    curso_id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Ingresa la nota del parcial 1: ");
                    parcial1 = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Ingresa la nota del parcial 2: ");
                    parcial3 = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Ingresa la nota del parcial 3: ");
                    parcial3 = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Ingresa la nota del final: ");
                    final_exam = sc.nextDouble();
                    sc.nextLine();
                    nuevaConexion.registrarCalificacion(estudiante_id, curso_id, parcial1, parcial2, parcial3, final_exam);

                    break;
                case 3:
                    System.out.println("3.- CALCULAR PROMEDIOS");
                    break;
                case 4:
                    System.out.println("4.- LISTADO DE ESTUDIANTES POR CURSO");
                    break;
                case 5:
                    System.out.println("5.- MOSTRAR HISTORIAL COMPLETO");
                    nuevaConexion.historialEstudiante("A2021001");

                    break;
                case 6:
                    System.out.println("0.- Salir");
                    break;

                default:
                    break;
            }

        } while (opc != 0);

    }

    /*private void matricularEstudiante() {

    }

    private void registrarCalificacion() {

    }

    private void calcularPromedio() {

    }

    private void listadoCurso() {

    }

    private void historialCompleto() {

    }*/

}
