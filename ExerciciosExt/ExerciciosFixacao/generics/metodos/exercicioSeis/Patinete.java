package generics.metodos.exercicioSeis;

public class Patinete implements Alugavel{

    private String codigo;
    private int bateria;
    private double diaria;

    public Patinete(String codigo, int bateria, double diaria) {
        this.codigo = codigo;
        this.bateria = bateria;
        this.diaria = diaria;
    }

    @Override
    public String getCodigo() {
        return codigo;
    }

    @Override
    public double getDiaria() {
        return diaria;
    }

    public int getBateria() {
        return bateria;
    }
}
