import java.util.Scanner;
public class Irpf {
    public static double calcularIRPF(double salario){
        if (salario <= 2259.20){
            return salario * 1;
        }
        else if (salario <= 2826.65){
            return salario * 0.075;
        }
        else if (salario <= 3751.05){
            return salario * 0.15;
        }
        else if (salario <= 4664.68){
            return salario * 0.2255;
        }else {return salario * 0.275;}
    }

    public void irpf(Scanner sc){

        System.out.println("Digite o seu nome:");
            String nome = sc.nextLine();
        
            System.out.println("Digite o seu sálario bruto:");
            double salario = Double.parseDouble(sc.nextLine());
            
            double desconto = calcularIRPF(salario);
            double salarioliquido = salario - desconto;
             System.out.println("Funcionário: " + nome);
            System.out.printf("Salário Bruto: R$ %.2f%n", salario);
            System.out.printf("Desconto IRPF: R$ %.2f%n", desconto);
            System.out.printf("Salário Líquido: R$ %.2f%n", salarioliquido);
    }
    
}
