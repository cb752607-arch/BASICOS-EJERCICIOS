public class Ejercicio03 {
    public static void main(String[] args) {
        int[] notas = {15, 18, 12, 17, 18};
        int suma = 0;

        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }

        double promedio = (double) suma / notas.length;
        System.out.println("Suma de notas: " + suma);
        System.out.println("Promedio: " + promedio);
    }
}
