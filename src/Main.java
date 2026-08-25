import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String resultado = RecebeDados();
        System.out.println(resultado);

    }
    public static String RecebeDados(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Por favor, digite um numero: ");
        double numero1 = sc.nextDouble();

        System.out.println("Por favor, digite um numero: ");
        double numero2 = sc.nextDouble();



        return ValidarDados(numero1, numero2);


    }

    public static String ValidarDados(double num1, double num2){
        Scanner sc = new Scanner(System.in);

        if (num1 == num2){
            return "Numeros iguais";
        }else if (num1 < num2){
            return "Segundo valor é maior";
        }else if(num1 > num2){
            return "Primeiro valor é maior";
        }

        return null;
    }
}
