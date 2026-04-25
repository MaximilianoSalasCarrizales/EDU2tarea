
public class Lista<T> {

    private Nodo<T> cabeza;
    private int tamanio;
    public Lista() {
        cabeza = null;
        tamanio = 0;
    }
    
    public int getTamanio() {
        return tamanio;
    }
   
    public boolean esVacia(){

        return (cabeza == null);

    }

    public void agregar( T valor){
     
        Nodo<T> nuevo = new Nodo<T>();

        nuevo.setValor(valor);
        if (esVacia()){

            cabeza = nuevo;
        }else{

            Nodo<T> aux = cabeza;
           while (aux.getSiguiente() != null){
                aux = aux.getSiguiente();
           }
           aux.setSiguiente(nuevo);
        }
        tamanio++;

    }

    public void insertar(int pos, T valor ) throws PosicionIlegalException{
        if (pos>=0 && pos<=tamanio){
            //es una posición valida
            Nodo<T> nuevo = new Nodo<>();
            nuevo.setValor(valor);
            if (pos == 0){
                //insertar al principio de la lista
                nuevo.setSiguiente(cabeza);
                cabeza = nuevo;
                

            }else{
                //el nodo se inserta el final de la lista
                if(pos ==tamanio){
                    Nodo<T> aux = cabeza;
                    while (aux.getSiguiente() != null){
                            aux = aux.getSiguiente();
                    }
                    aux.setSiguiente(nuevo);

                }else{
                    //insertar en el medio
                    Nodo<T> aux = cabeza;
                    for(int i= 0;i<=pos-2;i++){
                        aux = aux.getSiguiente();
                    }
                    Nodo<T> siguiente = aux.getSiguiente();
                    aux.setSiguiente(nuevo);
                    nuevo.setSiguiente(siguiente);

                }
            }
            tamanio++;

        }else{
            throw new PosicionIlegalException("Posicion ilegal al insertar");

        }
        
    }


    
    public void remover(int pos) throws PosicionIlegalException{
        if(pos>=0 && pos<tamanio){//posicion valida
            if(pos ==0){
                //el nodo a eliminar esta en la primera posicion
                cabeza = cabeza.getSiguiente();
                tamanio--;
            }else{ //remover al final o en medio
                Nodo<T> aux = cabeza;
                for(int i=0;i<=pos-2;i++){
                    aux = aux.getSiguiente();
                }
                Nodo<T> prox= aux.getSiguiente();
                aux.setSiguiente(prox.getSiguiente());
                tamanio--;

            }
            
        }else{
            throw new PosicionIlegalException("Posicion ilegal al remover");
        }
       
        

    }
    public T getValor(int pos) throws PosicionIlegalException{
       if(pos>=0 && pos<tamanio){ //posicion válida
            T valor;
            if (pos == 0){
                valor = cabeza.getValor();
                return valor;

            }else{ //al final o en medio
                Nodo<T> aux = cabeza;
                for(int i=0;i<=pos-1;i++){
                    aux = aux.getSiguiente();
                } 
                valor = aux.getValor();
                return valor;

            }

       }else{
        throw new PosicionIlegalException("Posicion ilegal al obtener valor");

       }
    }
    
    public void limpiar(){
        cabeza = null;
        tamanio = 0;
    }
    
    
}