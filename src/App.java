import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
       Scanner sc = new Scanner (System.in);
       // Instacio o Scanner somente na App e empresto ele as outras classes
        Calculadora cal = new Calculadora();
        cal.calcula(sc);

        Funcionario func = new Funcionario();
        func.Inss(sc); 

        Irpf calculoIrpf = new Irpf();
        calculoIrpf.irpf(sc);

        Idade converteridade = new Idade();
        converteridade.converterIdade(sc);
        
        sc.close();

    }
}