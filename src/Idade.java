import java.util.Scanner;
public class Idade {
        public void converterIdade(Scanner sc){
            System.out.println("Digite sua idade em dias:");

            int totalDias = Integer.parseInt(sc.nextLine());

            int anos = totalDias / 365;

            int sobraDias = totalDias % 365;

            int mes = sobraDias / 30;

            int diasFinais = sobraDias % 30;

            System.out.println(" A sua idade convertida é:" + anos +"anos," + mes+"meses," +diasFinais+"dias.");
        }
}
