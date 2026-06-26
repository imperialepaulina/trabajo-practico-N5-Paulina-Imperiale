public class Nodo {

    protected Object dato;
    protected Nodo izdo;
    protected Nodo dcho;

    // nodo hoja (sin hijos)
    public Nodo(Object valor) {
        dato = valor;
        izdo = dcho = null;
    }

    // nodo con dos subárboles ya existentes
    public Nodo(Nodo ramaIzdo, Object valor, Nodo ramaDcho) {
        this(valor);
        izdo = ramaIzdo;
        dcho = ramaDcho;
    }

    public Object valorNodo() {
        return dato;
    }

    public Nodo subarbolIzdo() {
        return izdo;
    }

    public Nodo subarbolDcho() {
        return dcho;
    }

    public void nuevoValor(Object d) {
        dato = d;
    }

    public void ramaIzdo(Nodo n) {
        izdo = n;
    }

    public void ramaDcho(Nodo n) {
        dcho = n;
    }
}