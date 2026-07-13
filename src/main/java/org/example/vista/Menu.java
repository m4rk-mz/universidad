package org.example.vista;
import org.example.dao.AlumnoDAO;
import org.example.dao.MaestroDAO;
import org.example.modelo.Alumno;
import org.example.modelo.Maestro;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Menu {
    private static final BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));
    private static final AlumnoDAO alumnoDAO = new AlumnoDAO();
    private static final Alumno alumno = new Alumno();
    private static final MaestroDAO maestroDAO = new MaestroDAO();
    private static final Maestro maestro = new Maestro();

    public static void inscribir() throws IOException {
        System.out.println("Número expediente: ");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));
        System.out.println("Nombre: ");
        alumno.setNombre(leer.readLine());
        System.out.println("Edad: ");
        alumno.setEdad(Integer.parseInt(leer.readLine()));
        System.out.println("Carrera: (TI, QUI, tec, MKT, IA)");
        alumno.setCarrera(leer.readLine());
        System.out.println("Cuatrimestre: ");
        alumno.setCuatrimestre(Integer.parseInt(leer.readLine()));
        alumnoDAO.nuevoAlumno(alumno);
        System.out.println("¡Alumno inscrito con éxito!");
    }

    public static void agregarProfesor() throws IOException {
        System.out.println("Número expediente: ");
        maestro.setNumEmpleado(Integer.parseInt(leer.readLine()));
        System.out.println("Nombre: ");
        maestro.setNombre(leer.readLine());
        System.out.println("Edad: ");
        maestro.setEdad(Integer.parseInt(leer.readLine()));
        System.out.println("Puesto: (Maestro, Tutor, Asesor, Suplente)");
        maestro.setPuesto(leer.readLine());
        System.out.println("Cedula profecional: ");
        maestro.setCedulaProfesional(leer.readLine());
        maestroDAO.nuevoMaestro(maestro);
        System.out.println("¡Profesor agregado con éxito!");
    }


    public static void mostrarA() {
        ArrayList<Alumno> alumnos = alumnoDAO.extraerAlumnos();
        for (Alumno alumno : alumnos) {
            System.out.println("--------------------Alumno-----------------------");
            System.out.println(alumno);
        }
    }

    public static void mostrarP() {
        ArrayList<Maestro> maestros = maestroDAO.extraerMaestros();
        for (Maestro maestro : maestros) {
            System.out.println("--------------------Profesor-----------------------");
            System.out.println(maestro);
        }
    }
    public static void buscar() throws IOException {
        System.out.println("Buscar alumno");
        System.out.println("Número expediente: ");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));
        ArrayList<Alumno> alumnos = alumnoDAO.buscarAlumno(alumno);
        for (Alumno alumno : alumnos) {
            System.out.println("--------------------Alumno-----------------------");
            System.out.println(alumno);
        }
    }
    public static void modificar() throws IOException {
        System.out.println("Modificar alumno por numero de expediente");
        System.out.println("Número expediente: ");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));
        System.out.println("Nombre: ");
        alumno.setNombre(leer.readLine());
        System.out.println("Edad: ");
        alumno.setEdad(Integer.parseInt(leer.readLine()));
        System.out.println("Carrera: (TI, QUI, tec, MKT, IA)");
        alumno.setCarrera(leer.readLine());
        System.out.println("Cuatrimestre: ");
        alumno.setCuatrimestre(Integer.parseInt(leer.readLine()));
        alumnoDAO.actualizarAlumno(alumno);
        System.out.println("¡Alumno modificado con éxito!");

    }

    public static void borrar() throws IOException {
        System.out.println("Borrar alumno");
        System.out.println("Número expediente: ");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));
        alumnoDAO.borrarAlumno(alumno);
        System.out.println("¡Alumno borrado con éxito!");

    }

    public static void buscarProfesor() throws IOException {
        System.out.println("Buscar profesor");
        System.out.println("Número de empleado: ");
        maestro.setNumEmpleado(Integer.parseInt(leer.readLine()));
        ArrayList<Maestro> maestros = maestroDAO.buscarMaestro(maestro);
        for (Maestro maestro : maestros) {
            System.out.println("--------------------Profesor-----------------------");
            System.out.println(maestro);
        }
    }

    public static void modificarProfesor() throws IOException {
        System.out.println("Modificar profesor por numero de empleado");
        System.out.println("Número de empleado: ");
        maestro.setNumEmpleado(Integer.parseInt(leer.readLine()));
        System.out.println("Nombre: ");
        maestro.setNombre(leer.readLine());
        System.out.println("Edad: ");
        maestro.setEdad(Integer.parseInt(leer.readLine()));
        System.out.println("Puesto: (Maestro, Tutor, Asesor, Suplente)");
        maestro.setPuesto(leer.readLine());
        System.out.println("Cedula profecional: ");
        maestro.setCedulaProfesional(leer.readLine());
        maestroDAO.actualizarMaestro(maestro);
        System.out.println("¡Profesor modificado con éxito!");
    }

    public static void borrarProfesor() throws IOException {
        System.out.println("Borrar profesor");
        System.out.println("Número de empleado: ");
        maestro.setNumEmpleado(Integer.parseInt(leer.readLine()));
        maestroDAO.borrarMaestro(maestro);
        System.out.println("¡Profesor borrado con éxito!");
    }

    public static void menu() throws IOException {
        int opcion = 0;
        int opcionA = 0;
        int opcionP = 0;
        while (opcion != 3) { // Corregido a 3 para que salir sea la opción 3
            System.out.println("1. Alumnos");
            System.out.println("2. Profesores");
            System.out.println("3. Salir");
            System.out.println("Opcion: ");
            try {
                opcion = Integer.parseInt(leer.readLine());
                switch (opcion) {
                    case 1:
                        opcionA = 0;
                        while (opcionA != 6) {
                            System.out.println("\n--- MENÚ DE CONTROL ---");
                            System.out.println("1. Inscribir nuevo alumno");
                            System.out.println("2. Mostrar todos los alumnos");
                            System.out.println("3. Modificar un alumno");
                            System.out.println("4. Borrar un alumno");
                            System.out.println("5. Buscar alumno");
                            System.out.println("6. Salir");
                            System.out.print("Selecciona una opción: ");

                            try {
                                opcionA = Integer.parseInt(leer.readLine());
                                switch (opcionA) {
                                    case 1:
                                        inscribir();
                                        break;
                                    case 2:
                                        mostrarA();
                                        break;
                                    case 3:
                                        modificar();
                                        break;
                                    case 4:
                                        borrar();
                                        break;
                                    case 5:
                                        buscar();
                                        break;
                                    case 6:
                                        System.out.println("Saliendo del sistema...");
                                        break;
                                    default:
                                        System.out.println("Opción no válida");
                                        break;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Por favor, introduce un número válido.");
                                opcionA = 0;
                            }
                        }
                        break;
                    case 2:
                        opcionP = 0;
                        while (opcionP != 6) {
                            System.out.println("\n--- MENÚ DE CONTROL ---");
                            System.out.println("1. Inscribir nuevo profesor");
                            System.out.println("2. Mostrar todos los profesores");
                            System.out.println("3. Modificar un profesor");
                            System.out.println("4. Borrar un profesor");
                            System.out.println("5. Buscar profesor");
                            System.out.println("6. Salir");
                            System.out.print("Selecciona una opción: ");

                            try {
                                opcionP = Integer.parseInt(leer.readLine());
                                switch (opcionP) {
                                    case 1:
                                        agregarProfesor();
                                        break;
                                    case 2:
                                        mostrarP();
                                        break;
                                    case 3:
                                        modificarProfesor();
                                        break;
                                    case 4:
                                        borrarProfesor();
                                        break;
                                    case 5:
                                        buscarProfesor();
                                        break;
                                    case 6:
                                        System.out.println("Volviendo al menú principal...");
                                        break;
                                    default:
                                        System.out.println("Opcion no valida");
                                        break;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Por favor seleccione un numero valido.");
                                opcionP = 0;
                            }
                        }
                        break;
                    case 3:
                        System.out.println("Saliendo de la aplicación...");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero valido.");
            }
        }
    }
}
