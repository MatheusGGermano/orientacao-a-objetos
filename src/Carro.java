public class Carro {

    public String modelo;
    public float preco;
    public int fabricacao;


    public Carro(String modelo, float preco, int fabricacao){
        this.modelo = modelo;
        this.preco = preco;
        this.fabricacao = fabricacao;
    }

    public String getModelo() {
        return modelo;
    }

    public int getFabricacao(){
        return fabricacao;
    }

    @Override
    public String toString() {
        return "Modelo: " + modelo + "\nAno de fabricação: " + fabricacao + "\nPreço: " + preco;
    }
}
