public class Alumno {
    private int matricula;
    private String nombre;
    private int cuatrimestre;
    private int prorrogas;

    public Alumno(int matricula, String nombre, int cuatrimestre, int prorrogas) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.cuatrimestre = cuatrimestre;
        this.prorrogas = prorrogas;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNombre() {
        return nombre;
    }
    public int getCuatrimestre() {
        return cuatrimestre;
    }
    public int getProrrogas() {
        return prorrogas;
    }
}
