package Entidades;

import java.util.Date;

public class Reporte {
    private String titulo; 
    private Date fechaGeneracion; 
    private String contenido; 

    public Reporte(String titulo, String contenido) {
        this.titulo = titulo;
        this.contenido = contenido;
        this.fechaGeneracion = new Date();
    }

    public void exportar() {
        System.out.println("\n*** Exportando Reporte ***");
        System.out.println("Titulo: " + titulo);
        System.out.println("El reporte ha sido convertido a formato PDF y listo para su distribucion.");
    }

    public String getContenido() { return contenido; }
}