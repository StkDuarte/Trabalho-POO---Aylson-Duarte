package POO.Ex2.ComPOO;

public abstract class Vendedor {
    private String nome;
    public Vendedor(String nome){ this.nome = nome; }
    public String getNome(){ return nome; }
    public abstract double calcularRemuneracao(); // comissão / salário
}