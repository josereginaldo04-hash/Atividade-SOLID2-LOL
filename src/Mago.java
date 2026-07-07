public class Mago implements AtacanteMagico {

    private String nome;

    public Mago(String nome) {
        this.nome = nome;
    }

    @Override
    public void atacarMagicamente() {
        System.out.println(nome + " lançou uma bola de fogo causando dano mágico!");
    }
}