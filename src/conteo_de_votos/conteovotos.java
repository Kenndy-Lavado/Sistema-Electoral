package conteo_de_votos;

import modelo.MesaElectoral;
import modelo.ActaElectoral;

public class conteovotos {

    public static int contarVotos(MesaElectoral[] mesas, int totalMesas) {
        int totalVotantesEfectivos = 0;
        for (int i = 0; i < totalMesas; i++) {
            ActaElectoral acta = mesas[i].getActa();
            if (acta != null) {
                totalVotantesEfectivos += acta.getTotalVotantesEfectivos();
            }
        }
        return totalVotantesEfectivos;
    }
}

