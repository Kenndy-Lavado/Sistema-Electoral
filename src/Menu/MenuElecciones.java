package Menu;

import java.util.Scanner;
import modelo.*;
import Metodos.*;

public class MenuElecciones {
    private static MetodosCandidatos metodoCandidato = new MetodosCandidatos(50);
    private static MetodoGestionPartidoPolitico metodoPartido = new MetodoGestionPartidoPolitico(20);
    private static MetodosMiembroDeMesa metodoMiembro = new MetodosMiembroDeMesa(30);
    private static MetodosMesaElectoral metodoMesa = new MetodosMesaElectoral(20);
    private static MetodosEleccion metodoEleccion = new MetodosEleccion(10);
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Agregar algunos datos de ejemplo
        cargarDatosEjemplo();

        int opcion;
        do {
            System.out.println("\n=== SISTEMA DE ELECCIONES ===");
            System.out.println("1. Gestionar Candidatos");
            System.out.println("2. Gestionar Partidos Políticos");
            System.out.println("3. Gestionar Miembros de Mesa");
            System.out.println("4. Gestionar Mesas Electorales");
            System.out.println("5. Gestionar Elecciones");
            System.out.println("6. Generar Reportes");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    menuCandidatos();
                    break;
                case 2:
                    menuPartidos();
                    break;
                case 3:
                    menuMiembros();
                    break;
                case 4:
                    menuMesas();
                    break;
                case 5:
                    menuElecciones();
                    break;
                case 6:
                    menuReportes();
                    break;
                case 7:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 7);
    }

    private static void cargarDatosEjemplo() {
        // Partidos
        PartidoPolitico p1 = new PartidoPolitico("Partido Rojo", "PR", "Carlos López");
        PartidoPolitico p2 = new PartidoPolitico("Partido Azul", "PA", "Marta Sánchez");
        metodoPartido.agregar(p1);
        metodoPartido.agregar(p2);

        // Candidatos
        metodoCandidato.agregar(new Candidato("Juan", "Perez", "11111111", p1));
        metodoCandidato.agregar(new Candidato("María", "Lopez", "22222222", p2));
        metodoCandidato.agregar(new Candidato("Pedro", "Gómez", "33333333", null));

        // Miembros de mesa
        metodoMiembro.agregar(new MiembroDeMesa("Ana", "Torres", "presidente"));
        metodoMiembro.agregar(new MiembroDeMesa("Luis", "Flores", "secretario"));
        metodoMiembro.agregar(new MiembroDeMesa("Carla", "Díaz", "vocal"));

        // Mesas
        MesaElectoral m1 = new MesaElectoral("M001");
        MesaElectoral m2 = new MesaElectoral("M002");
        m1.agregarMiembro(metodoMiembro.getMiembro(0));
        m1.agregarMiembro(metodoMiembro.getMiembro(1));
        metodoMesa.agregar(m1);
        metodoMesa.agregar(m2);

        // Elección
        Eleccion e1 = new Eleccion("23/02/2026", "Municipal", 10, 5);
        e1.agregarCandidato(metodoCandidato.getCandidato(0));
        e1.agregarCandidato(metodoCandidato.getCandidato(1));
        e1.agregarMesa(m1);
        e1.agregarMesa(m2);
        metodoEleccion.agregar(e1);
    }

    private static void menuCandidatos() {
        System.out.println("\n--- GESTIÓN DE CANDIDATOS ---");
        System.out.println("1. Listar candidatos");
        System.out.println("2. Agregar candidato");
        System.out.println("3. Modificar candidato");
        System.out.println("4. Eliminar candidato");
        System.out.print("Opción: ");
        int op = scanner.nextInt();
        scanner.nextLine();

        switch (op) {
            case 1:
                metodoCandidato.listar();
                break;
            case 2: {
                System.out.print("Nombres: ");
                String nombres = scanner.nextLine();
                System.out.print("Apellidos: ");
                String apellidos = scanner.nextLine();
                System.out.print("DNI: ");
                String dni = scanner.nextLine();
                System.out.print("Partido (nombre): ");
                String nomPartido = scanner.nextLine();
                PartidoPolitico partido = null;
                int posPartido = metodoPartido.buscarPorNombre(nomPartido);
                if (posPartido != -1) {
                    partido = metodoPartido.getPartido(posPartido);
                }
                Candidato c = new Candidato(nombres, apellidos, dni, partido);
                if (metodoCandidato.agregar(c)) {
                    System.out.println("Candidato agregado.");
                } else {
                    System.out.println("Error: no hay espacio.");
                }
                break;
            }
            case 3: {
                System.out.print("DNI del candidato a modificar: ");
                String dni = scanner.nextLine();
                System.out.print("Nuevos nombres: ");
                String nombres = scanner.nextLine();
                System.out.print("Nuevos apellidos: ");
                String apellidos = scanner.nextLine();
                if (metodoCandidato.modificar(dni, nombres, apellidos)) {
                    System.out.println("Candidato modificado.");
                } else {
                    System.out.println("No se encontró el candidato.");
                }
                break;
            }
            case 4: {
                System.out.print("DNI del candidato a eliminar: ");
                String dni = scanner.nextLine();
                if (metodoCandidato.eliminar(dni)) {
                    System.out.println("Candidato eliminado.");
                } else {
                    System.out.println("No se encontró el candidato.");
                }
                break;
            }
            default:
                System.out.println("Opción no válida.");
        }
    }

    private static void menuPartidos() {
        System.out.println("\n--- GESTIÓN DE PARTIDOS ---");
        System.out.println("1. Listar partidos");
        System.out.println("2. Agregar partido");
        System.out.println("3. Modificar partido");
        System.out.println("4. Eliminar partido");
        System.out.print("Opción: ");
        int op = scanner.nextInt();
        scanner.nextLine();

        switch (op) {
            case 1:
                metodoPartido.listar();
                break;
            case 2: {
                System.out.print("Nombre: ");
                String nombre = scanner.nextLine();
                System.out.print("Sigla: ");
                String sigla = scanner.nextLine();
                System.out.print("Representante legal: ");
                String rep = scanner.nextLine();
                PartidoPolitico p = new PartidoPolitico(nombre, sigla, rep);
                if (metodoPartido.agregar(p)) {
                    System.out.println("Partido agregado.");
                } else {
                    System.out.println("Error: no hay espacio.");
                }
                break;
            }
            case 3: {
                System.out.print("Nombre del partido a modificar: ");
                String nombre = scanner.nextLine();
                System.out.print("Nuevo nombre: ");
                String nuevoNombre = scanner.nextLine();
                System.out.print("Nueva sigla: ");
                String nuevaSigla = scanner.nextLine();
                System.out.print("Nuevo representante: ");
                String nuevoRep = scanner.nextLine();
                if (metodoPartido.modificar(nombre, nuevoNombre, nuevaSigla, nuevoRep)) {
                    System.out.println("Partido modificado.");
                } else {
                    System.out.println("No se encontró el partido.");
                }
                break;
            }
            case 4: {
                System.out.print("Nombre del partido a eliminar: ");
                String nombre = scanner.nextLine();
                if (metodoPartido.eliminar(nombre)) {
                    System.out.println("Partido eliminado.");
                } else {
                    System.out.println("No se encontró el partido.");
                }
                break;
            }
            default:
                System.out.println("Opción no válida.");
        }
    }

    private static void menuMiembros() {
        System.out.println("\n--- GESTIÓN DE MIEMBROS DE MESA ---");
        System.out.println("1. Listar miembros");
        System.out.println("2. Agregar miembro");
        System.out.println("3. Modificar miembro");
        System.out.println("4. Eliminar miembro");
        System.out.print("Opción: ");
        int op = scanner.nextInt();
        scanner.nextLine();

        switch (op) {
            case 1:
                metodoMiembro.listar();
                break;
            case 2: {
                System.out.print("Nombres: ");
                String nombres = scanner.nextLine();
                System.out.print("Apellidos: ");
                String apellidos = scanner.nextLine();
                System.out.print("Tipo (presidente/secretario/vocal): ");
                String tipo = scanner.nextLine();
                try {
                    MiembroDeMesa m = new MiembroDeMesa(nombres, apellidos, tipo);
                    if (metodoMiembro.agregar(m)) {
                        System.out.println("Miembro agregado.");
                    } else {
                        System.out.println("Error: no hay espacio.");
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                break;
            }
            case 3: {
                System.out.print("Posición del miembro a modificar (0 a " + (metodoMiembro.getTotalMiembros()-1) + "): ");
                int pos = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Nuevos nombres: ");
                String nombres = scanner.nextLine();
                System.out.print("Nuevos apellidos: ");
                String apellidos = scanner.nextLine();
                System.out.print("Nuevo tipo: ");
                String tipo = scanner.nextLine();
                if (metodoMiembro.modificar(pos, nombres, apellidos, tipo)) {
                    System.out.println("Miembro modificado.");
                } else {
                    System.out.println("Posición no válida.");
                }
                break;
            }
            case 4: {
                System.out.print("Posición del miembro a eliminar (0 a " + (metodoMiembro.getTotalMiembros()-1) + "): ");
                int pos = scanner.nextInt();
                scanner.nextLine();
                if (metodoMiembro.eliminar(pos)) {
                    System.out.println("Miembro eliminado.");
                } else {
                    System.out.println("Posición no válida.");
                }
                break;
            }
            default:
                System.out.println("Opción no válida.");
        }
    }

    private static void menuMesas() {
        System.out.println("\n--- GESTIÓN DE MESAS ELECTORALES ---");
        System.out.println("1. Listar mesas");
        System.out.println("2. Agregar mesa");
        System.out.println("3. Asignar miembro a mesa");
        System.out.println("4. Asignar acta a mesa");
        System.out.println("5. Eliminar mesa");
        System.out.print("Opción: ");
        int op = scanner.nextInt();
        scanner.nextLine();

        switch (op) {
            case 1:
                metodoMesa.listar();
                break;
            case 2: {
                System.out.print("Código de mesa: ");
                String codigo = scanner.nextLine();
                MesaElectoral m = new MesaElectoral(codigo);
                if (metodoMesa.agregar(m)) {
                    System.out.println("Mesa agregada.");
                } else {
                    System.out.println("Error: no hay espacio.");
                }
                break;
            }
            case 3: {
                System.out.print("Código de mesa: ");
                String codMesa = scanner.nextLine();
                int posMesa = metodoMesa.buscarPorCodigo(codMesa);
                if (posMesa == -1) {
                    System.out.println("Mesa no encontrada.");
                    return;
                }
                MesaElectoral mesa = metodoMesa.getMesa(posMesa);
                System.out.print("Nombre del miembro a asignar (nombres): ");
                String nomMiembro = scanner.nextLine();
                System.out.print("Apellidos: ");
                String apeMiembro = scanner.nextLine();
                int posMiembro = metodoMiembro.buscarPorNombre(nomMiembro, apeMiembro);
                if (posMiembro == -1) {
                    System.out.println("Miembro no encontrado.");
                    return;
                }
                mesa.agregarMiembro(metodoMiembro.getMiembro(posMiembro));
                System.out.println("Miembro asignado a la mesa.");
                break;
            }
            case 4: {
                System.out.print("Código de mesa: ");
                String codMesa = scanner.nextLine();
                int posMesa = metodoMesa.buscarPorCodigo(codMesa);
                if (posMesa == -1) {
                    System.out.println("Mesa no encontrada.");
                    return;
                }
                MesaElectoral mesa = metodoMesa.getMesa(posMesa);
                System.out.print("Número de acta: ");
                String numActa = scanner.nextLine();
                ActaElectoral acta = new ActaElectoral(numActa, mesa);
                System.out.print("Título: ");
                acta.setTitulo(scanner.nextLine());
                System.out.print("Fecha: ");
                acta.setFecha(scanner.nextLine());
                System.out.print("Hora: ");
                acta.setHora(scanner.nextLine());
                System.out.print("Lugar: ");
                acta.setLugar(scanner.nextLine());
                System.out.print("Total votantes registrados: ");
                acta.setTotalVotantesRegistrados(scanner.nextInt());
                scanner.nextLine();
                System.out.print("Votos blancos: ");
                acta.setVotosBlancos(scanner.nextInt());
                scanner.nextLine();
                System.out.print("Votos nulos: ");
                acta.setVotosNulos(scanner.nextInt());
                scanner.nextLine();
                System.out.print("Observaciones: ");
                acta.setObservaciones(scanner.nextLine());
                mesa.setActa(acta);
                System.out.println("Acta asignada a la mesa.");
                break;
            }
            case 5: {
                System.out.print("Código de mesa a eliminar: ");
                String codigo = scanner.nextLine();
                if (metodoMesa.eliminar(codigo)) {
                    System.out.println("Mesa eliminada.");
                } else {
                    System.out.println("Mesa no encontrada.");
                }
                break;
            }
            default:
                System.out.println("Opción no válida.");
        }
    }

    private static void menuElecciones() {
        System.out.println("\n--- GESTIÓN DE ELECCIONES ---");
        System.out.println("1. Listar elecciones");
        System.out.println("2. Agregar elección");
        System.out.println("3. Agregar candidato a elección");
        System.out.println("4. Agregar mesa a elección");
        System.out.println("5. Eliminar elección");
        System.out.print("Opción: ");
        int op = scanner.nextInt();
        scanner.nextLine();

        switch (op) {
            case 1:
                metodoEleccion.listar();
                break;
            case 2: {
                System.out.print("Fecha (dd/mm/aaaa): ");
                String fecha = scanner.nextLine();
                System.out.print("Tipo (municipal/nacional/referéndum): ");
                String tipo = scanner.nextLine();
                System.out.print("Capacidad máxima de candidatos: ");
                int capCand = scanner.nextInt();
                System.out.print("Capacidad máxima de mesas: ");
                int capMesas = scanner.nextInt();
                scanner.nextLine();
                Eleccion e = new Eleccion(fecha, tipo, capCand, capMesas);
                if (metodoEleccion.agregar(e)) {
                    System.out.println("Elección agregada.");
                } else {
                    System.out.println("Error: no hay espacio.");
                }
                break;
            }
            case 3: {
                System.out.print("Posición de la elección (0 a " + (metodoEleccion.getTotalElecciones()-1) + "): ");
                int posE = scanner.nextInt();
                scanner.nextLine();
                Eleccion e = metodoEleccion.getEleccion(posE);
                if (e == null) {
                    System.out.println("Elección no encontrada.");
                    return;
                }
                System.out.print("DNI del candidato: ");
                String dni = scanner.nextLine();
                int posC = metodoCandidato.buscarPorDni(dni);
                if (posC == -1) {
                    System.out.println("Candidato no encontrado.");
                    return;
                }
                e.agregarCandidato(metodoCandidato.getCandidato(posC));
                System.out.println("Candidato agregado a la elección.");
                break;
            }
            case 4: {
                System.out.print("Posición de la elección (0 a " + (metodoEleccion.getTotalElecciones()-1) + "): ");
                int posE = scanner.nextInt();
                scanner.nextLine();
                Eleccion e = metodoEleccion.getEleccion(posE);
                if (e == null) {
                    System.out.println("Elección no encontrada.");
                    return;
                }
                System.out.print("Código de mesa: ");
                String codMesa = scanner.nextLine();
                int posM = metodoMesa.buscarPorCodigo(codMesa);
                if (posM == -1) {
                    System.out.println("Mesa no encontrada.");
                    return;
                }
                e.agregarMesa(metodoMesa.getMesa(posM));
                System.out.println("Mesa agregada a la elección.");
                break;
            }
            case 5: {
                System.out.print("Posición de la elección a eliminar (0 a " + (metodoEleccion.getTotalElecciones()-1) + "): ");
                int pos = scanner.nextInt();
                scanner.nextLine();
                if (metodoEleccion.eliminar(pos)) {
                    System.out.println("Elección eliminada.");
                } else {
                    System.out.println("Posición no válida.");
                }
                break;
            }
            default:
                System.out.println("Opción no válida.");
        }
    }

    private static void menuReportes() {
        System.out.println("\n--- GENERACIÓN DE REPORTES ---");
        System.out.println("1. Reporte de elección");
        System.out.println("2. Reporte de mesa");
        System.out.print("Opción: ");
        int op = scanner.nextInt();
        scanner.nextLine();

        switch (op) {
            case 1: {
                System.out.print("Posición de la elección (0 a " + (metodoEleccion.getTotalElecciones()-1) + "): ");
                int pos = scanner.nextInt();
                scanner.nextLine();
                Eleccion e = metodoEleccion.getEleccion(pos);
                if (e == null) {
                    System.out.println("Elección no encontrada.");
                    return;
                }
                // Usar ReporteEleccion de Generaciondeinfomes
                Generaciondeinfomes.ReporteEleccion reporte = new Generaciondeinfomes.ReporteEleccion(e);
                reporte.generarReporte();
                break;
            }
            case 2: {
                System.out.print("Código de mesa: ");
                String codigo = scanner.nextLine();
                int pos = metodoMesa.buscarPorCodigo(codigo);
                if (pos == -1) {
                    System.out.println("Mesa no encontrada.");
                    return;
                }
                MesaElectoral mesa = metodoMesa.getMesa(pos);
                Generaciondeinfomes.ReporteMesaElectoral reporte = new Generaciondeinfomes.ReporteMesaElectoral(mesa);
                reporte.generarReporte();
                break;
            }
            default:
                System.out.println("Opción no válida.");
        }
    }
}