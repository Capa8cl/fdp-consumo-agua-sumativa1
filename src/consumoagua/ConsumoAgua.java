//
// Actividad Sumativa 1
// Resolviendo con decisiones y repeticiones
// Fabrizio Fernandini
//

package consumoagua;

import java.util.Scanner;


public class ConsumoAgua {

    public static void main(String[] args) {

        // ENTRADA (INPUT)
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa la temperatura (grados C): ");
        int temp = sc.nextInt();
        String clima = null;
        int botellas = 0;

        // PROCESO (PROCESS)
        if (temp <= 10) {
            clima = "Hace frio";
            botellas = 2;
        } else if (temp >= 11 && temp <= 25) {
            clima = "Clima templado";
            botellas = 4;
        } else if (temp >= 26 && temp <= 40) {
            clima = "Hace calor";
            botellas = 6;
        } else if (temp > 40) {
            clima = "Calor extremo";
            botellas = 8;
        }

        int contador = 1;
        double acumulado = 0;

        while (contador <= botellas) {
            acumulado = acumulado + 0.5;
            System.out.println("Toma tu botella N. " + contador + " de agua de 500CC para no deshidratarte, el acumulado es " + acumulado + ".");
            contador++;
        }

        // SALIDA (OUTPUT)
        System.out.println("Consumo total de agua al final del dia: " + acumulado + " litros.");


        sc.close();
    }

}
