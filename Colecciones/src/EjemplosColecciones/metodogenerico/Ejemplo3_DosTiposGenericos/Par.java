package EjemplosColecciones.metodogenerico.Ejemplo3_DosTiposGenericos;

public class Par<T, U> {

    private T primero;
    private U segundo;

    public Par(T primero, U segundo) {
        this.primero = primero;
        this.segundo = segundo;
    }

    public T getPrimero() {
        return primero;
    }

    public U getSegundo() {
        return segundo;
    }
}
