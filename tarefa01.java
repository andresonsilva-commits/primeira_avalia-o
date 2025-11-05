import java.util.Scanner;

public class tarefa01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("--------------------");
        System.out.println("Digite seu nome: ");
        String nome = sc.nextLine();
        System.out.println("--------------------");
        System.out.println("Digite a primeira nota: ");
        double nota01 = sc.nextDouble();
        System.out.println("--------------------");
        System.out.println("Digite a segunda nota: ");
        double nota02 = sc.nextDouble();
        System.out.println("--------------------");
        System.out.println("Digite a terceira nota: ");
        double nota03 = sc.nextDouble();
        System.out.println("--------------------");
        System.out.println("Digite a quarta nota: ");
        double nota04 = sc.nextDouble();
        System.out.println("--------------------");
        System.out.println("Digite a quinta nota: ");
        double nota05 = sc.nextDouble();
        System.out.println("--------------------");
        System.out.println("Digite a sexta nota: ");
        double nota06 = sc.nextDouble();
        System.out.println("--------------------");
        System.out.println("Digite a setima nota: ");
        double nota07 = sc.nextDouble();
        System.out.println("--------------------");
        System.out.println("Digite a oitava nota: ");
        double nota08 = sc.nextDouble();
        System.out.println("--------------------");
        double semestre1 = (nota01+nota02)/2;
        System.out.println("Sua nota do 1° Bimestre é: " + semestre1);
        System.out.println("--------------------");
        double semestre2 = (nota03+nota04)/2;
        System.out.println("Sua nota do 2° Bimestre é: " + semestre2);
        System.out.println("--------------------");
        double semestre3 = (nota05+nota06)/2;
        System.out.println("Sua nota do 3° Bimestre é: " + semestre3);
        System.out.println("--------------------");
        double semestre4 = (nota07+nota08)/2;
        System.out.println("Sua nota do 4° Bimestre é: " + semestre4);
        System.out.println("--------------------");
        double media = (nota01+nota02);
        System.out.println(nome+" sua media final é: " + media);







    }
}
