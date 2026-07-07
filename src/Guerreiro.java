public class Guerreiro implements AtacanteFisico {

    private String nome;

    public Guerreiro(String nome) {
        this.nome = nome;
    }

    @Override
    public void atacarFisicamente() {
        System.out.println(nome + " atacou com sua espada causando dano físico!");
    }
}