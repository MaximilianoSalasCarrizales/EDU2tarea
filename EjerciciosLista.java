

public class EjerciciosLista {

    // EJERCICIO 1: Agenda de contactos
    static class Contacto {
        String nombre, telefono, correo;

        Contacto(String nombre, String telefono, String correo) {
            this.nombre = nombre;
            this.telefono = telefono;
            this.correo = correo;
        }

        public String toString() {
            return nombre + " | " + telefono + " | " + correo;
        }
    }

    static Lista<Contacto> agenda = new Lista<>();

    static void agregarContacto(String nombre, String tel, String correo) {
        agenda.agregar(new Contacto(nombre, tel, correo));
        System.out.println("Agregado: " + nombre);
    }

    static void buscarContacto(String nombre) throws PosicionIlegalException {
        for (int i = 0; i < agenda.getTamanio(); i++) {
            Contacto c = agenda.getValor(i);
            if (c.nombre.equalsIgnoreCase(nombre)) {
                System.out.println("Encontrado: " + c);
                return;
            }
        }
        System.out.println("No encontrado: " + nombre);
    }

    static void eliminarContacto(String nombre) throws PosicionIlegalException {
        for (int i = 0; i < agenda.getTamanio(); i++) {
            if (agenda.getValor(i).nombre.equalsIgnoreCase(nombre)) {
                agenda.remover(i);
                System.out.println("Eliminado: " + nombre);
                return;
            }
        }
        System.out.println("No encontrado: " + nombre);
    }

    static void mostrarAgenda() throws PosicionIlegalException {
        System.out.println("-- Agenda --");
        for (int i = 0; i < agenda.getTamanio(); i++) {
            System.out.println(agenda.getValor(i));
        }
    }

    // EJERCICIO 2: Carrito de compras
    static class Producto {
        String nombre;
        int cantidad;
        double precio;

        Producto(String nombre, int cantidad, double precio) {
            this.nombre = nombre;
            this.cantidad = cantidad;
            this.precio = precio;
        }

        public String toString() {
            return nombre + " x" + cantidad + " $" + (cantidad * precio);
        }
    }

    static Lista<Producto> carrito = new Lista<>();

    static void agregarProducto(String nombre, int cantidad, double precio) {
        carrito.agregar(new Producto(nombre, cantidad, precio));
        System.out.println("Agregado: " + nombre);
    }

    static void eliminarProducto(String nombre) throws PosicionIlegalException {
        for (int i = 0; i < carrito.getTamanio(); i++) {
            if (carrito.getValor(i).nombre.equalsIgnoreCase(nombre)) {
                carrito.remover(i);
                System.out.println("Eliminado: " + nombre);
                return;
            }
        }
    }

    static void mostrarCarrito() throws PosicionIlegalException {
        double total = 0;
        System.out.println("-- Carrito --");
        for (int i = 0; i < carrito.getTamanio(); i++) {
            Producto p = carrito.getValor(i);
            System.out.println(p);
            total += p.cantidad * p.precio;
        }
        System.out.println("Total: $" + total);
    }

    // EJERCICIO 3: Tareas pendientes
    static class Tarea {
        String titulo;
        String prioridad;
        boolean completada;

        Tarea(String titulo, String prioridad) {
            this.titulo = titulo;
            this.prioridad = prioridad;
            this.completada = false;
        }

        public String toString() {
            String estado = completada ? "[X]" : "[ ]";
            return estado + " " + titulo + " (" + prioridad + ")";
        }
    }

    static Lista<Tarea> tareas = new Lista<>();

    static void agregarTarea(String titulo, String prioridad) {
        tareas.agregar(new Tarea(titulo, prioridad));
        System.out.println("Tarea agregada: " + titulo);
    }

    static void completarTarea(String titulo) throws PosicionIlegalException {
        for (int i = 0; i < tareas.getTamanio(); i++) {
            if (tareas.getValor(i).titulo.equalsIgnoreCase(titulo)) {
                tareas.getValor(i).completada = true;
                System.out.println("Completada: " + titulo);
                return;
            }
        }
    }

    static void mostrarTareas() throws PosicionIlegalException {
        System.out.println("-- Tareas --");
        for (int i = 0; i < tareas.getTamanio(); i++) {
            System.out.println(tareas.getValor(i));
        }
    }

    public static void main(String[] args) throws PosicionIlegalException {

        // --- Ejercicio 1 ---
        System.out.println("=== Agenda de Contactos ===");
        agregarContacto("Ana Garcia", "6671234567", "ana@gmail.com");
        agregarContacto("Luis Martinez", "6679876543", "luis@gmail.com");
        agregarContacto("Sofia Ramirez", "6675551234", "sofia@gmail.com");
        mostrarAgenda();
        buscarContacto("Luis Martinez");
        eliminarContacto("Sofia Ramirez");
        mostrarAgenda();

        // --- Ejercicio 2 ---
        System.out.println("\n=== Carrito de Compras ===");
        agregarProducto("Leche", 2, 22.50);
        agregarProducto("Pan", 1, 45.00);
        agregarProducto("Huevos", 1, 55.00);
        mostrarCarrito();
        eliminarProducto("Pan");
        mostrarCarrito();

        // --- Ejercicio 3 ---
        System.out.println("\n=== Tareas Pendientes ===");
        agregarTarea("Estudiar parcial", "ALTA");
        agregarTarea("Comprar comida", "BAJA");
        agregarTarea("Entregar tarea", "ALTA");
        mostrarTareas();
        completarTarea("Estudiar parcial");
        mostrarTareas();
    }
}
