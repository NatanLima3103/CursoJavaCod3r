package generics.metodos.exercicioSeis;

public class Bicicleta implements Alugavel{

    private String codigo;
    private String modelo;
    private double diaria;

    public Bicicleta(String codigo, String modelo, double diaria) {
        this.codigo = codigo;
        this.modelo = modelo;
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

    public String getModelo() {
        return modelo;
    }
}
