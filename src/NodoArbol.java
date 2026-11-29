public class NodoArbol {
    private Alumno alumno;
    private NodoArbol nodoIzquierdo;
    private NodoArbol nodoDerecho;

    public NodoArbol(Alumno alumno) {
        this.alumno = alumno;
        this.nodoIzquierdo = null; //no tiene subarboles
        this.nodoDerecho = null;
    }
    public Alumno getAlumno() {
        return alumno;
    }
    public NodoArbol getNodoIzquierdo() {
        return nodoIzquierdo;
    }
    public NodoArbol getNodoDerecho() {
        return nodoDerecho;
    }

    //funcion para insertar
    public boolean insertar(Alumno nuevoAlumno) {
        if(nuevoAlumno.getMatricula() < this.alumno.getMatricula()){
            //insertar lado izquierdo
            if(this.nodoIzquierdo == null){
                this.nodoIzquierdo = new NodoArbol(nuevoAlumno); //se añade un nuevo nodo
                return true;
            }else {
                return this.nodoIzquierdo.insertar(nuevoAlumno); //se vuelve a llamar la funciom
            }
        } else if(nuevoAlumno.getMatricula() > this.alumno.getMatricula()) {
            //insetar lado derecho
                if(this.nodoDerecho == null){
                    this.nodoDerecho = new NodoArbol(nuevoAlumno);
                    return true;
                } else{
                    return this.nodoDerecho.insertar(nuevoAlumno);
                }
                } else {
                    return false;
            }
        }
    }
