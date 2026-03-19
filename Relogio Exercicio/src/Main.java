import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        int x =0, y =0, z =0;
        Relogio rel = new Relogio();
        Scanner teclado = new Scanner(System.in);

        System.out.printf("Digite as horas:");
        x = teclado.nextInt();
        rel.horas = x;
        System.out.printf("Digite os minutos:");
        y = teclado.nextInt();
        rel.minutos = y;
        System.out.printf("Digite os segundos:");
        z = teclado.nextInt();
        rel.segundos = z;
        rel.mostrarHorario();
        System.out.printf("\nO total de segundos: %d",rel.totalizarSegundos());
    }
}