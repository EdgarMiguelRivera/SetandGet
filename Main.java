public class Main{
    public static void main (String[] args){

        PedirDatos lector = new PedirDatos();
        Juegosx nuevJuegosx = new Juegosx();

        //Registro
        System.out.println("Bienvenido al registro de video juegos ");
        nuevJuegosx.setTitulo(lector.pedirCadena("Ingrese le titulo"));
        nuevJuegosx.setGenero(lector.pedirCadena("Ingrese el genero del juego "));
        nuevJuegosx.setClasificacion(lector.pedirCadena("Ingrese la clasificaion del juego"));
        nuevJuegosx.setAno(lector.pedirCadena("Ingrese el año de salida "));
        nuevJuegosx.setSeccion(lector.pedirChar("Ingrese la seccion donde se encuentra el juego "));
        nuevJuegosx.setDisponibilidad(lector.pedirBooleano("Ingrese el status del juego "));



        //Mostrar resumen
        System.out.println(" Nombre del juego:  "+nuevJuegosx.getTitulo());
        System.out.println(" Genero del juego:  "+nuevJuegosx.getGenero());
        System.out.println(" Clasificaion del juego:  "+nuevJuegosx.getClasificaion());
        System.out.println(" Año del juego:  "+nuevJuegosx.getAno());
        System.out.println(" Seccion del juego:  "+nuevJuegosx.getSeccion());
        System.out.println(" Status del juego:  "+nuevJuegosx.getDisponibilidad());
    }
}