public class Main {
    public static void main(String[] args) {
        Cirurgiao cirurgiao = new Cirurgiao("Dr. João", "CRM12345", "Cardiologia Intervencionista");
        ClinicoGeral clinicoGeral = new ClinicoGeral("Dra. Ana", "CRM67890", 12);

        System.out.println(cirurgiao);
        cirurgiao.atenderPaciente("Maria");
        cirurgiao.realizarEletrocardiograma("Maria");

        System.out.println(clinicoGeral);
        clinicoGeral.vacinarCrianca("Joãozinho");
    }
}
