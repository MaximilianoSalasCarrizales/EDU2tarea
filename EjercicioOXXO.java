

public class EjercicioOXXO {

    static class Persona {
        String nombre;
        int edad;

        Persona(String nombre, int edad) {
            this.nombre = nombre;
            this.edad = edad;
        }
    }

    public static void main(String[] args) throws PosicionIlegalException {

        Cola<Persona> fila1 = new Cola<>();
        Cola<Persona> fila2 = new Cola<>();

        // Fila 1: Pedro(20), Juan(15), Harry(19)
        fila1.enqueue(new Persona("Pedro", 20));
        fila1.enqueue(new Persona("Juan", 15));
        fila1.enqueue(new Persona("Harry", 19));

        // Fila 2: Luis(18), Uriel(29)
        fila2.enqueue(new Persona("Luis", 18));
        fila2.enqueue(new Persona("Uriel", 29));

        System.out.println("Orden de pago:");

        while (!fila1.esVacia() || !fila2.esVacia()) {
            Persona elegida;

            if (fila1.esVacia()) {
                elegida = fila2.dequeue();
            } else if (fila2.esVacia()) {
                elegida = fila1.dequeue();
            } else {
                Persona p1 = fila1.frente();
                Persona p2 = fila2.frente();
                if (p1.edad <= p2.edad) {
                    elegida = fila1.dequeue();
                } else {
                    elegida = fila2.dequeue();
                }
            }

            System.out.println(elegida.nombre + " " + elegida.edad);
        }

        System.out.println("Fila 1");
    }
}
