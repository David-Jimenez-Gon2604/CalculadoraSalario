
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //creando una estancia de scanner
        Scanner cs = new Scanner(System.in);

        //ingresa el nombre del empleado
        System.out.println("Ingrese el nombre del empleado");
        String nombre = cs.nextLine();

        //pedir horas trabajadas
        System.out.println("Ingresa tus horas trabajadas");
        int  horas = cs.nextInt();


        System.out.println("Ingresa tu pagoo por hora");
        double pagohora = cs.nextDouble();

        //calcular salario bruto
        Double SalarioBruto = horas * pagohora;

        //calcular ISR 10%
        Double ISR = SalarioBruto * 0.10;

        //salario final
        Double SalarioFinal = SalarioBruto - ISR;


        System.out.println("Nombre del empleado: "+ nombre);
        System.out.println("salario bruto: "+ SalarioBruto);
        System.out.println("ISR 10% " + ISR);
        System.out.println("Salario final " + SalarioFinal);

        if (SalarioFinal >= 12000){
            System.out.println("Empleado con ingresos altos!!");
        }

    }
}