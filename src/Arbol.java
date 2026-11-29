public class Arbol {
    NodoArbol nodoInicial;

    public Arbol() {
        //inicializa el arbol sin valores
        this.nodoInicial = null;
    }
    public boolean insertar(Alumno alumno) {
        if(this.nodoInicial == null) {
            this.nodoInicial = new NodoArbol(alumno);
            return true;
        }else{
            return this.nodoInicial.insertar(alumno);
        }
    }

    //Inorder solo de prorrogas
    public void mostrarInordenProrrogas(){
        this.inordenProrrogas(this.nodoInicial);
    }
    public void inordenProrrogas (NodoArbol nodo){
        if(nodo == null){
            return; //detener recursividad caso base
        }else {
            inordenProrrogas(nodo.getNodoIzquierdo());
            if(nodo.getAlumno().getProrrogas() > 0){
                System.out.printf("%-9d | %-20s | %-9d%n", nodo.getAlumno().getMatricula(),
                        nodo.getAlumno().getNombre(), nodo.getAlumno().getProrrogas());
            }
            inordenProrrogas(nodo.getNodoDerecho());
        }
    }

    //Inorden lista completa
    public void ordernarInorden(){
        this.inorden(this.nodoInicial);
    }
    public void inorden(NodoArbol nodo){
        if(nodo == null){
            return;
        }else {
            inorden(nodo.getNodoIzquierdo());
            System.out.printf("%-9d | %-20s%n", nodo.getAlumno().getMatricula(), nodo.getAlumno().getNombre());
            inorden(nodo.getNodoDerecho());
        }
    }
    public boolean estaVacio(){
        return this.nodoInicial == null;
    }

}
