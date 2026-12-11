package generics.classeGenerica.exercicioSete;

public class Documento {

    private String codigo;
    private String assunto;

    public Documento(String codigo, String assunto) {
        this.codigo = codigo;
        this.assunto = assunto;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getAssunto() {
        return assunto;
    }

    @Override
    public String toString() {
        return codigo + " - " + assunto;
    }
}
