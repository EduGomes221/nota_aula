public class Medico {
    protected String nome;
    protected String crm;

    public Medico(String nome, String crm) {
        this.nome = nome;
        this.crm = crm;
    }

    public void atenderPaciente(String paciente) {
        System.out.println("Médico " + nome + " está atendendo o paciente " + paciente + ".");
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | CRM: " + crm;
    }
}
