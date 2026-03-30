import java.util.Scanner;
public class Funcionario {
    public static double calcularINSS(double salario){
        if (salario <= 1412.00){
            return salario * 0.075;
        } else if (salario <= 2662.68 ){
            return salario * 0.09;
        } else if (salario <=4000.03){
            return salario * 0.12;
        }else if  (salario <= 7786.02){
            return salario * 0.14;
        } else {return salario *0.14;}

    
    }

    public void Inss(Scanner sc){
            System.out.println("Digite o seu nome:");
            String nome = sc.nextLine();
        
            System.out.println("Digite o seu sálario bruto:");
            double salario = Double.parseDouble(sc.nextLine());

            double desconto = calcularINSS(salario);
            double salarioliquido = salario - desconto;

            System.out.println("Funcionário: " + nome);
            System.out.printf("Salário Bruto: R$ %.2f%n", salario);
            System.out.printf("Desconto INSS: R$ %.2f%n", desconto);
            System.out.printf("Salário Líquido: R$ %.2f%n", salarioliquido);
    }
}

