import java.util.Arrays;
import java.util.Scanner;

public class joc {
    public static void main(String[] args) {
        exe2();
    }

    public static void exe2() {
        /*
         * 1.
         * Pinta un taulell de 4 x 4.
         * 
         * 2.
         * Genera aleatòriament un vaixell en una de les caselles, però no l'ensenyis.
         * 
         * 3. Demana a l'usuari que entri una coordenada en el format B1, A4, per
         * exemple.
         * 
         * 4. Si no l'encerta diu les coordenades i aigua, per exemple, B1 = AIGUA i
         * segueix jugant.
         * 
         * 5.
         * Si encerta la casella on està el vaixell GUANYA: TOCAT i ENFONSAT, acaba
         * el joc i mostra la posició del vaixell.
         * 
         * 6. Que mostri la quantitat de intents que ha fet.
         */
        Scanner scan = new Scanner(System.in);
        String[][] matriu = new String[4][4];
        int vaixell = (int) (Math.random() * 16) + 1;

        for (int j = 0; j < matriu.length; j++) {
            for (int i = 0; i < matriu.length; i++) {
                matriu[j][i] = "X";
            }
        }

        String coordenada = "";
        char[] taule = { 'A', 'B', 'C', 'D', '1', '2', '3', '4' };

        boolean bucle = true;
        int intents = 0;

        do {
            for (int i = 0; i < matriu.length; i++) {
                System.out.print(taule[i] + " ");
            }
            System.out.println();

            for (int j = 0; j < matriu.length; j++) {
                for (int i = 0; i < matriu.length; i++) {
                    System.out.print(matriu[j][i] + " ");
                }
                System.out.println(taule[j + 4]);
            }

            // System.out.println("Vaixell: " + taule[vaixell / 4] + taule[(vaixell % 4) +
            // 4]);

            System.out.print("Escriu la coordenade: ");
            coordenada = scan.nextLine();
            if (coordenada.length() == 2 && coordenada.toUpperCase().charAt(0) == taule[vaixell / 4]
                    && coordenada.toUpperCase().charAt(1) == taule[(vaixell % 4) + 4]) {
                System.out.println(
                        "TOCAT i ENFONSAT posició del vaixell: " + taule[vaixell / 4] + taule[(vaixell % 4) + 4]
                                + " intents: " + intents);
                bucle = false;
                break;
            } else {
                System.out.println("Coordenada: " + coordenada + " = AIGUA");
                if (coordenada.length() == 2) {
                    int a = 0;
                    int b = 0;
                    for (int i = 0; i < 4; i++) {
                        if (coordenada.toUpperCase().charAt(1) == taule[i + 4]) {
                            a = i;
                        }
                        if (coordenada.toUpperCase().charAt(0) == taule[i]) {
                            b = i;
                        }
                    }
                    matriu[a][b] = "A";
                }
                intents++;
            }
        } while (bucle);
        scan.close();
        System.out.println("Gracies per jugar al joc dels vaixells!");
    }
}