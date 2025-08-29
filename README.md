**Sistema de Folha de Pagamento**

Este projeto é uma aplicação simples em Java desenvolvida para calcular o pagamento de funcionários, demonstrando conceitos fundamentais de Programação Orientada a Objetos (POO), como Herança e Polimorfismo.

O sistema solicita os dados de um número N de funcionários, que podem ser de dois tipos: funcionários próprios ou terceirizados. Ao final, exibe uma lista com o nome de cada funcionário e o valor total a ser pago.

☕ **Tecnologias Utilizadas**

    Java

--> **Funcionalidades Principais**

    Cadastro de múltiplos funcionários.

    Diferenciação entre funcionários próprios e terceirizados.

    Cálculo de pagamento para funcionários próprios (horas trabalhadas * valor por hora).

    Cálculo de pagamento para funcionários terceirizados, que inclui uma despesa adicional com um bônus (horas * valor por hora + 110% da despesa adicional).

    Exibição de uma lista consolidada com os pagamentos de todos os funcionários.

--> **Estrutura do Projeto**

O projeto está organizado no seguinte pacote de entidades:

    entities

        Employee.java: É a superclasse (classe-mãe) que representa um funcionário genérico. Contém os atributos básicos:

            name: Nome do funcionário.

            hours: Horas trabalhadas.

            valuePerHour: Valor por hora.

            payment(): Método para calcular o pagamento.

        OutsourcedEmployee.java: É a subclasse que herda de Employee. Representa um funcionário terceirizado e possui um atributo adicional:

            additionalCharge: Despesa adicional.

            @Override payment(): Sobrescreve o método de pagamento para incluir o cálculo da despesa adicional.

    application

        Program.java: Classe principal da aplicação, responsável por:

            Receber os dados de entrada do usuário.

            Instanciar os objetos (Employee ou OutsourcedEmployee).

            Armazenar todos os objetos em uma única lista (List<Employee>), demonstrando o polimorfismo.

            Percorrer a lista e exibir o resultado final.

--> **Como Executar**

    Certifique-se de ter o Java Development Kit (JDK) instalado.

    Clone ou baixe este repositório.

    Abra o projeto em sua IDE Java preferida (Eclipse, IntelliJ, VS Code, etc.).

    Localize e execute o arquivo Program.java.

    O programa será executado no console, onde você poderá inserir os dados solicitados.

--> **Exemplo de Uso**

Abaixo está um exemplo de interação com o programa via console:

    Enter the number of employees: 3
    
    Employee #1 data:
    Outsourced (y/n)? n
    Name: Alex
    Hours: 50
    Value per hour: 20.00
    
    Employee #2 data:
    Outsourced (y/n)? y
    Name: Bob
    Hours: 100
    Value per hour: 15.00
    Additional charge: 200.00
    
    Employee #3 data:
    Outsourced (y/n)? n
    Name: Maria
    Hours: 60
    Value per hour: 20.00
    
    PAYMENTS:
    Alex - $ 1000.00
    Bob - $ 1720.00
    Maria - $ 1200.00