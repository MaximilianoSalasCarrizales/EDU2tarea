

public class Pila<T> {

    private Lista<T> lista;

    public Pila() {
        lista = new Lista<>();
    }

    public void push(T valor) {
        lista.agregar(valor);
    }

    public T pop() throws PosicionIlegalException {
        T valor = lista.getValor(lista.getTamanio() - 1);
        lista.remover(lista.getTamanio() - 1);
        return valor;
    }

    public T peek() throws PosicionIlegalException {
        return lista.getValor(lista.getTamanio() - 1);
    }

    public boolean esVacia() {
        return lista.esVacia();
    }
}
