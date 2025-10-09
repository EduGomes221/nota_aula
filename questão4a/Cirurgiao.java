public class Cirurgiao extends Medico {
    private String especialidade;

    public Cirurgiao(String nome, String crm, String especialidade) {
        super(nome, crm);
        this.especialidade = especialidade;
    }

    public void realizarEletrocardiograma(String paciente) {
        System.out.println(nome + " está realizando um eletrocardiograma em " + paciente + ".");
    }

    @Override
    public String toString() {
        return super.toString() + " | Especialidade: " + especialidade;
    }
}
