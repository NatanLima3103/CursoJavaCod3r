package generics.classeGenerica.exercicioUm;

public class Gaveta {

    private Object item;

    public void guardar(Object item){
        this.item = item;
    }

    public Object retirar() {
        return item;
    }
}
