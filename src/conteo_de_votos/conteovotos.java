package conteo_de_votos;

import modelo.Candidato;
import modelo.MesaElectoral;
import modelo.ActaElectoral;

public class conteovotos {

    /**
     * Cuenta los votos de todas las mesas y actualiza los totales de cada candidato.
     * Por ahora, solo muestra un mensaje porque el acta aún no tiene los votos por candidato.
     */
    public static void contarVotos(MesaElectoral[] mesas, int totalMesas,
                                    Candidato[] candidatos, int totalCandidatos) {
        System.out.println("Iniciando conteo de votos...");
        System.out.println("Total de mesas: " + totalMesas);

        // Recorremos cada mesa
        for (int i = 0; i < totalMesas; i++) {
            ActaElectoral acta = mesas[i].getActa();
            if (acta != null) {
                System.out.println("Mesa " + mesas[i].getCodigo() + " tiene acta " + acta.getNumeroActa());
                // Aquí iría la lógica para sumar los votos de los candidatos.
                // Como no tenemos los votos por candidato en el acta, no hacemos nada.
                // En el futuro, podrías agregar un arreglo de votos en ActaElectoral.
            } else {
                System.out.println("Mesa " + mesas[i].getCodigo() + " no tiene acta.");
            }
        }
        System.out.println("Conteo finalizado.");
    }

    /**
     * Muestra en consola los resultados actuales de los candidatos.
     */
    public static void generarResultados(Candidato[] candidatos, int totalCandidatos) {
        System.out.println("=====================================");
        System.out.println("       RESULTADOS ELECTORALES       ");
        System.out.println("=====================================");
        for (int i = 0; i < totalCandidatos; i++) {
            System.out.println(candidatos[i].mostrarDatos());
            System.out.println("-------------------------------------");
        }
    }

    /**
     * Calcula el total de votos emitidos (suma de votos de candidatos + blancos + nulos)
     * y lo retorna como un entero.
     */
    public static int totalVotosEmitidos(Candidato[] candidatos, int totalCandidatos,
                        int totalBlancos, int totalNulos) {
        int suma = totalBlancos + totalNulos;
        for (int i = 0; i < totalCandidatos; i++) {
            suma += candidatos[i].getVotos() + candidatos[i].getVotosPreferenciales();
        }
        return suma;
    }
}