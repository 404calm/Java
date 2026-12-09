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

package com.universidad;
import java.util.Scanner;

public class Main {
    Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        //GestorDatos nuevaConexion = new GestorDatos();
        GestorDatos.openConnection();
    }
/* 
    //METODOS PROPIOS DEL MAIN 
    private void clearSlate() {
        System.out.print("\033[H\033[2J");
    }

    private void esperaIntro() {
        System.out.println("\n[Pulse intro para continuar]");
        sc.nextLine();
    }

    private void menu(){
        int opc;
        do {
            clearSlate();
            System.out.println("===== UNIVERSIDAD =====\n");
            System.out.println("1.- MATRICULAR ESTUDIANTES\r\n" + //
                                "2.- REGISTRAR CALIFICACIONES\r\n" + //
                                "3.- CALCULAR PROMEDIOS\r\n" + //
                                "4.- LISTADO DE ESTUDIANTES POR CURSO\r\n"+ //
                                "5.- MOSTRAR HISTORIAL COMPLETO\r\n"+ //
                                "0.- Salir");
            System.out.print("\t Seleccione opción: ");
            opc = Integer.parseInt(sc.nextLine());
            switch (opc) {
                case 1:
                    System.out.println("1.- MATRICULAR ESTUDIANTES");

                    break;
                case 2:
                    System.out.println("2.- REGISTRAR CALIFICACIONES");
                    break;
                case 3:
                    System.out.println("3.- CALCULAR PROMEDIOS");
                    break;
                case 4:
                    System.out.println("4.- LISTADO DE ESTUDIANTES POR CURSO");
                    break;
                case 5:
                    System.out.println("5.- MOSTRAR HISTORIAL COMPLETO");
                    break;
                case 6:
                    System.out.println("0.- Salir");
                    break;
            
                default:
                    break;
            }

        } while (opc !=0);

    }

    private void matricularEstudiante(){

    }
    private void registrarCalificacion(){

    }
    private void calcularPromedio(){

    }
    private void listadoCurso(){

    }
    private void historialCompleto(){

    }*/

}