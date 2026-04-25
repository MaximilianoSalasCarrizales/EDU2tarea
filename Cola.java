

public class Cola<T> {

    private Lista<T> lista;

    public Cola() {
        lista = new Lista<>();
    }

    public void enqueue(T valor) {
        lista.agregar(valor);
    }

    public T dequeue() throws PosicionIlegalException {
        T valor = lista.getValor(0);
        lista.remover(0);
        return valor;
    }

    public T frente() throws PosicionIlegalException {
        return lista.getValor(0);
    }

    public boolean esVacia() {
        return lista.esVacia();
    }

    public int getTamanio() {
        return lista.getTamanio();
    }
}
