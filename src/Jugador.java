import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import javax.swing.JPanel;

public class Jugador {
    private final int TOTAL_CARTAS = 10;
    private final int MARGEN_IZQUIERDA = 10;
    private final int MARGEN_SUPERIOR = 10;
    private final int DISTANCIA = 40;

    private Random r = new Random();
    private Carta[] cartas = new Carta[TOTAL_CARTAS];

    public void repartir() {
        for (int i = 0; i < TOTAL_CARTAS; i++) {
            cartas[i] = new Carta(r);
        }
    }

    public void mostrar(JPanel pnl) {
        pnl.setLayout(null);
        pnl.removeAll();
        int xCarta = MARGEN_IZQUIERDA + TOTAL_CARTAS * DISTANCIA;
        for (Carta carta : cartas) {
            carta.mostrar(xCarta, MARGEN_SUPERIOR, pnl);
            xCarta -= DISTANCIA;
        }
        pnl.repaint();
    }

    public String getGrupos() {
        StringBuilder resultado = new StringBuilder();

       
        int[] contadores = new int[NombreCarta.values().length];
        for (Carta carta : cartas) {
            contadores[carta.getNombre().ordinal()]++;
        }

       
        boolean[] enGrupo = new boolean[TOTAL_CARTAS];

        boolean hayGrupos = false;
        StringBuilder sbGrupos = new StringBuilder();
        for (int i = 0; i < contadores.length; i++) {
            if (contadores[i] >= 2) {
                hayGrupos = true;
                sbGrupos.append(Grupo.values()[contadores[i]].toString())
                        .append(" de ").append(NombreCarta.values()[i].toString()).append("\n");
                
                for (int j = 0; j < TOTAL_CARTAS; j++) {
                    if (cartas[j].getNombre().ordinal() == i) {
                        enGrupo[j] = true;
                    }
                }
            }
        }

        
        boolean[] enEscalera = new boolean[TOTAL_CARTAS];
        StringBuilder sbEscaleras = new StringBuilder();
        boolean hayEscaleras = false;

        for (Pinta pinta : Pinta.values()) {
            
            List<int[]> cartasPinta = new ArrayList<>(); 
            for (int j = 0; j < TOTAL_CARTAS; j++) {
                if (cartas[j].getPinta() == pinta) {
                    cartasPinta.add(new int[]{cartas[j].getOrdenEnPinta(), j});
                }
            }
            if (cartasPinta.size() < 3) continue;

            
            cartasPinta.sort((a, b) -> a[0] - b[0]);

            
            int inicio = 0;
            while (inicio < cartasPinta.size()) {
                int fin = inicio;
                while (fin + 1 < cartasPinta.size() &&
                        cartasPinta.get(fin + 1)[0] == cartasPinta.get(fin)[0] + 1) {
                    fin++;
                }
                int longitud = fin - inicio + 1;
                if (longitud >= 2) {
                    hayEscaleras = true;
                    sbEscaleras.append("Escalera de ")
                            .append(NombreCarta.values()[cartasPinta.get(inicio)[0] - 1])
                            .append(" a ")
                            .append(NombreCarta.values()[cartasPinta.get(fin)[0] - 1])
                            .append(" de ").append(pinta).append("\n");
                    for (int k = inicio; k <= fin; k++) {
                        enEscalera[cartasPinta.get(k)[1]] = true;
                    }
                }
                inicio = fin + 1;
            }
        }

        
        int puntosSobrantes = 0;
        for (int j = 0; j < TOTAL_CARTAS; j++) {
            if (!enGrupo[j] && !enEscalera[j]) {
                puntosSobrantes += cartas[j].getValor();
            }
        }

        
        if (!hayGrupos && !hayEscaleras) {
            resultado.append("No se encontraron grupos ni escaleras.\n");
        } else {
            if (hayGrupos) {
                resultado.append("=== GRUPOS ===\n").append(sbGrupos);
            }
            if (hayEscaleras) {
                resultado.append("=== ESCALERAS ===\n").append(sbEscaleras);
            }
        }
        resultado.append("\n=== PUNTOS SOBRANTES: ").append(puntosSobrantes).append(" ===");
        if (puntosSobrantes == 0) {
            resultado.append("\n¡No sobran puntos!");
        }

        return resultado.toString();
    }
}
