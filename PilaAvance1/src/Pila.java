
public class Pila {

    private Nodo cima;
    private int tamanio;

    public Pila() {
        this.cima = null;
        this.tamanio = 0;
    }

    //Apila una nueva llamada a rutina
    public void push(String nombreRutina, String tipoRetorno) {
        Nodo nuevo = new Nodo(nombreRutina, tipoRetorno);
        nuevo.setSiguiente(cima);
        cima = nuevo;
        tamanio++;
        System.out.println("Apilado: " + nuevo);
    }

    //Desapila la rutina en curso y la retorna
    public Nodo pop() {
        if (estaVacia()) {
            System.out.println("La pila esta vacia");
            return null;
        }
        Nodo eliminado = cima;
        cima = cima.getSiguiente();
        eliminado.setSiguiente(null);
        tamanio--;
        System.out.println("Desapilado: " + eliminado);
        return eliminado;
    }

    //Retorna la rutina en la cima sin desapilarla
    public Nodo peek() {
        if (estaVacia()) {
            System.out.println("La pila esta vacia");
            return null;
        }
        return cima;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public int tamanio() {
        return tamanio;
    }

    //Elimina todos los elementos de la pila
    public void vaciar() {
        cima = null;
        tamanio = 0;
        System.out.println("Pila vaciada");
    }

    //Muestra el contenido de la pila de cima a fondo
    public void mostrar() {
        if (estaVacia()) {
            System.out.println("La pila esta vacia");
            return;
        }
        System.out.println("--- Stack trace (cima -> fondo) ---");
        Nodo actual = cima;
        int nivel = tamanio;
        while (actual != null) {
            System.out.println(nivel + ". " + actual);
            actual = actual.getSiguiente();
            nivel--;
        }
        System.out.println("Total de llamadas activas: " + tamanio);
    }
}
