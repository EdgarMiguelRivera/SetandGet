public class Juegosx{

    private String titulo;
    private String genero;
    private String clasificaion;
    private String ano;
    private boolean diponibilidad;
    private char seccion;


    public void setTitulo(String titulo){
        this.titulo=titulo;
    }

    public void setGenero(String genero){
        this.genero=genero;
    }

    public void setClasificacion(String clasificacion){
        this.clasificaion=clasificacion;
    }

    public void setAno(String ano){
        this.ano=ano;
    }

    public void setDisponibilidad(boolean diponibilidad){
        this.diponibilidad=diponibilidad;
    }

    public void setSeccion(char seccion){
        this.seccion=seccion;
    }


    public String getTitulo(){
        return this.titulo;
    }

    public String getGenero(){
        return this.genero;
    }

    public String getClasificaion(){
        return this.clasificaion;
    }

    public String getAno(){
        return this.ano;
    }

    public boolean getDisponibilidad(){
        return this.diponibilidad;
    }

    public char getSeccion(){
        return this.seccion;
    }
}