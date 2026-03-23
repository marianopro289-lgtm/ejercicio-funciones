import java.util.Scanner;

public class PromedioNotas {

    public static double calcularPromedio(double n1, double n2, double n3) {
        double promedio = (n1 + n2 + n3) / 3;
        return promedio;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Ingrese la nota 1: ");
        double nota1 = sc.nextDouble();

        System.out.print("Ingrese la nota 2: ");
        double nota2 = sc.nextDouble();

        System.out.print("Ingrese la nota 3: ");
        double nota3 = sc.nextDouble();


        double resultado = calcularPromedio(nota1, nota2, nota3);

        System.out.println("El promedio es: " + resultado);
        sc.close();
    }
}