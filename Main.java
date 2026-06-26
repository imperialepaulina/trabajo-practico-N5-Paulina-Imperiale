
public class Main {

    public static void main(String[] args) {

        ArbolBinario arbol;
        Nodo a1, a2, a;

        try {
            PilaVector pila = new PilaVector();

            // Subárbol de Mariela
            a1 = ArbolBinario.nuevoArbol(null, "Paulina", null);
            a2 = ArbolBinario.nuevoArbol(null, "Mateo", null);
            a = ArbolBinario.nuevoArbol(a1, "Mariela", a2);
            pila.insertar(a);

            // Subárbol de Vanesa
            a1 = ArbolBinario.nuevoArbol(null, "Santiago", null);
            a2 = ArbolBinario.nuevoArbol(null, "Gisell", null);
            a = ArbolBinario.nuevoArbol(a1, "Vanesa", a2);
            pila.insertar(a);

            a2 = (Nodo) pila.quitar();   // vanesa
            a1 = (Nodo) pila.quitar();   // mariela

            // Raiz Raul 
            a = ArbolBinario.nuevoArbol(a1, "Raul", a2);

            
            arbol = new ArbolBinario(a);

            System.out.println("Árbol construido correctamente.");
            System.out.println("¿El árbol está vacío? " + arbol.esVacio());
            System.out.println("Valor de la raíz: " + arbol.raiz.valorNodo());
            System.out.println("Hijo izquierdo de la raíz: " + arbol.raiz.subarbolIzdo().valorNodo());
            System.out.println("Hijo derecho de la raíz: " + arbol.raiz.subarbolDcho().valorNodo());
            System.out.println("Nieto (izdo de Mariela): " + arbol.raiz.subarbolIzdo().subarbolIzdo().valorNodo());
            System.out.println("Nieto (dcho de Mariela): " + arbol.raiz.subarbolIzdo().subarbolDcho().valorNodo());
            System.out.println("Nieto (izdo de Vanesa): " + arbol.raiz.subarbolDcho().subarbolIzdo().valorNodo());
            System.out.println("Nieto (dcho de Vanesa): " + arbol.raiz.subarbolDcho().subarbolDcho().valorNodo());


        } catch (Exception e) {
            System.out.println("Error al manipular la pila: " + e.getMessage());
        }
    }
}