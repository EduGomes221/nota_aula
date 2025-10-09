public class ClinicoGeral extends Medico {
    private int anosExperiencia;

    public ClinicoGeral(String nome, String crm, int anosExperiencia) {
        super(nome, crm);
        this.anosExperiencia = anosExperiencia;
    }

    public void vacinarCrianca(String paciente) {
        System.out.println(nome + " está vacinando a criança " + paciente + ".");
    }

    @Override
    public String toString() {
        return super.toString() + " | Clínico Geral com " + anosExperiencia + " anos de experiência";
    }
}
