package entities;

/**
 * Representa um funcionário terceirizado, uma especialização da classe Employee.
 * Esta classe herda os atributos básicos de um funcionário e adiciona uma despesa
 * específica, além de possuir uma regra de cálculo de pagamento própria.
 *
 * @author Bruno Santos
 * @version 1.0
 * @see Employee
 */
public class OutsourcedEmployee extends Employee {

    /**
     * Custo adicional associado à contratação do serviço terceirizado.
     */
    private Double additionalCharge;

    /**
     * Construtor padrão. Invoca o construtor da superclasse {@link Employee}.
     */
    public OutsourcedEmployee() {
        super();
    }

    /**
     * Construtor que inicializa um funcionário terceirizado com todos os dados.
     * Utiliza o construtor da superclasse para inicializar os atributos herdados.
     *
     * @param name             Nome do funcionário.
     * @param hours            Total de horas trabalhadas.
     * @param valuesPerHour    Valor pago por hora de trabalho.
     * @param additionalCharge Custo adicional específico do serviço terceirizado.
     */
    public OutsourcedEmployee(String name, Integer hours, Double valuesPerHour, Double additionalCharge) {
        // Chama o construtor da classe pai (Employee) para definir os atributos herdados.
        super(name, hours, valuesPerHour);
        this.additionalCharge = additionalCharge;
    }

    /**
     * Obtém o valor da despesa adicional.
     *
     * @return O valor da despesa adicional.
     */
    public Double getAdditionalCharge() {
        return additionalCharge;
    }

    /**
     * Define o valor da despesa adicional.
     *
     * @param additionalCharge O novo valor da despesa adicional.
     */
    public void setAdditionalCharge(Double additionalCharge) {
        this.additionalCharge = additionalCharge;
    }

    /**
     * Sobrescreve o método de cálculo de pagamento para aplicar a regra de negócio de terceirizados.
     * O cálculo consiste no pagamento base (herdado de {@link Employee}) somado a um bônus de
     * 110% sobre o valor da despesa adicional.
     *
     * @return O valor total e final do pagamento para o funcionário terceirizado.
     */
    @Override
    public Double payment() {
        // Reutiliza o cálculo de pagamento da superclasse e adiciona a lógica específica.
        return super.payment() + additionalCharge * 1.1;
    }
}