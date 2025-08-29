package entities;

/**
 * Representa a entidade de um funcionário padrão no sistema.
 * Esta classe serve como superclasse para tipos mais específicos de funcionários,
 * encapsulando os atributos e comportamentos comuns a todos.
 *
 * @author Bruno Santos
 * @version 1.0
 */
public class Employee {

    // Atributos encapsulados que definem o estado de um funcionário.
    private String name;
    private Integer hours;
    private Double valuesPerHour;

    /**
     * Construtor padrão (sem argumentos).
     * Necessário para frameworks que utilizam reflexão, como JPA ou Jackson.
     */
    public Employee() {
    }

    /**
     * Construtor que inicializa um objeto Employee com todos os seus atributos.
     *
     * @param name O nome do funcionário.
     * @param hours O total de horas trabalhadas.
     * @param valuesPerHour O valor recebido por hora de trabalho.
     */
    public Employee(String name, Integer hours, Double valuesPerHour) {
        this.name = name;
        this.hours = hours;
        this.valuesPerHour = valuesPerHour;
    }

    /**
     * Obtém o nome do funcionário.
     *
     * @return O nome atual do funcionário.
     */
    public String getName() {
        return name;
    }

    /**
     * Define ou atualiza o nome do funcionário.
     *
     * @param name O novo nome para o funcionário.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Obtém a quantidade de horas trabalhadas.
     *
     * @return O total de horas.
     */
    public Integer getHours() {
        return hours;
    }

    /**
     * Define ou atualiza a quantidade de horas trabalhadas.
     *
     * @param hours O novo total de horas.
     */
    public void setHours(Integer hours) {
        this.hours = hours;
    }

    /**
     * Obtém o valor pago por hora.
     *
     * @return O valor por hora.
     */
    public Double getValuesPerHour() {
        return valuesPerHour;
    }

    /**
     * Define ou atualiza o valor pago por hora.
     *
     * @param valuesPerHour O novo valor por hora.
     */
    public void setValuesPerHour(Double valuesPerHour) {
        this.valuesPerHour = valuesPerHour;
    }

    /**
     * Calcula o pagamento total do funcionário com base na regra de negócio padrão.
     * A implementação base realiza o cálculo de (valor por hora * horas trabalhadas).
     * <p>
     * Este método é projetado para ser sobrescrito (override) por subclasses que
     * possuam lógicas de pagamento diferentes (ex: bônus, taxas adicionais).
     *
     * @return O valor total do pagamento a ser recebido, como um {@code Double}.
     */
    public Double payment() {
        return valuesPerHour * hours;
    }
}