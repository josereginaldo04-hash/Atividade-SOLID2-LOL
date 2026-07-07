public class Paladino implements AtacanteFisico, AtacanteMagico {

    private String nome;

    public Paladino(String nome) {
        this.nome = nome;
    }

    @Override
    public void atacarFisicamente() {
        System.out.println(nome + " atacou com seu martelo sagrado causando dano físico!");
    }

    @Override
    public void atacarMagicamente() {
        System.out.println(nome + " utilizou uma magia de cura e luz divina!");
    }
}