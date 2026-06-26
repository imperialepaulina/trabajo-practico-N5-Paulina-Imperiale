public class ArbolBinario {

    protected Nodo raiz;

    // árbol vacío
    public ArbolBinario() {
        raiz = null;
    }

    // árbol con nodo raíz ya construido
    public ArbolBinario(Nodo raiz) {
        this.raiz = raiz;
    }

    boolean esVacio() {
        return raiz == null;
    }

    // estático,crea un nuevo nodo a partir de dos subárboles y un dato
    public static Nodo nuevoArbol(Nodo ramaIzqda, Object dato, Nodo ramaDrcha) {
        return new Nodo(ramaIzqda, dato, ramaDrcha);
    }
}