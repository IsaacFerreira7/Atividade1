import java.util.Scanner;
public class Calculadora {


    public float soma (float v1, float v2){
        return v1+v2;
    }
    public float subtracao(float v1, float v2){
        return v1 - v2;
    }
    public float multip(float v1, float v2){
        return v1*v2;
    }
    public float div(float v1, float v2){
        if (v2 == 0){
            System.out.println("Não e Possivel dividir por zero");
        return 0;}
        return v1/v2;
    }
public void calcula(Scanner sc) {
    Calculadora cal = new Calculadora();
    System.out.println("Digite o primeiro valor:");
    float v1 = Float.parseFloat(sc.nextLine());
    
    System.out.println("Digite o segundo valor:");
    float v2 = Float.parseFloat(sc.nextLine());

    System.out.println("O resultado da Soma dos dois número é = " + cal.soma(v1, v2));
    System.out.println("O resultado da Subtração dos dois números é = " + cal.subtracao(v1, v2));
    System.out.println("O resultado da Multiplicação dos dois número é = " + cal.multip(v1, v2));
    System.out.println(" O resultado da Divisão dos dois número é = " + cal.div(v1, v2));
}
}
