package application;

import entities.Employee;
import entities.OutsourcedEmployee;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * Classe principal da aplicação de folha de pagamento.
 * Orquestra a entrada de dados, o processamento e a exibição dos pagamentos dos funcionários,
 * servindo como exemplo prático de polimorfismo e herança.
 *
 * @author Bruno Santos
 * @version 1.0
 */
public class Program {

    /**
     * Ponto de entrada (entry point) da aplicação.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {

        // Garante que o separador decimal seja o ponto (.), evitando InputMismatchException em locales diferentes.
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        // Lista polimórfica para armazenar instâncias de Employee e suas subclasses.
        List<Employee> list = new ArrayList<>();

        System.out.print("Enter the number of employees: ");
        int n = sc.nextInt();

        // Loop de coleta de dados para cada funcionário.
        for(int i=1; i<=n; i++) {
            System.out.println("Employee #" + i + " data:");
            System.out.print("Outsourced (y/n)? ");
            char ch = sc.next().charAt(0);

            System.out.print("Name: ");
            // Limpa o buffer do scanner. O sc.nextInt() anterior consome o número, mas não a quebra de linha (enter).
            // Esta chamada é crucial para a correta leitura do nome (sc.nextLine()) a seguir.
            sc.nextLine();
            String name = sc.nextLine();

            System.out.print("Hours: ");
            int hours = sc.nextInt();

            System.out.print("Value per hour: ");
            double valuePerHour = sc.nextDouble();

            // Lógica de negócio para instanciar o tipo de funcionário correto com base na entrada.
            if (ch == 'y') {
                System.out.print("Additional charge: ");
                double additionalCharge = sc.nextDouble();
                list.add(new OutsourcedEmployee(name, hours, valuePerHour, additionalCharge));
            }
            else {
                list.add(new Employee(name, hours, valuePerHour));
            }
        }

        System.out.println();
        System.out.println("PAYMENTS:");

        // Itera sobre a lista de funcionários para exibir os pagamentos calculados.
        for (Employee employee : list) {
            // A chamada a `employee.payment()` invoca o método apropriado (da superclasse ou da subclasse)
            // em tempo de execução, devido ao polimorfismo. O `String.format` garante a formatação monetária.
            System.out.println(employee.getName() + " - $ " + String.format("%.2f", employee.payment()));
        }

        // Libera os recursos do sistema alocados pelo Scanner.
        sc.close();
    }
}