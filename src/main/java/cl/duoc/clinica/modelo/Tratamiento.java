package cl.duoc.clinica.modelo;

/**
 * Representa a cualquier tratamiento dental que realiza la clínica.
 * Define los datos comunes y delega en cada tipo de tratamiento el cálculo del costo.
 */
public abstract class Tratamiento {

    private int id;
    private String descripcion;
    private int sesiones;
    private int duracion;

    protected Tratamiento() {
    }

    public Tratamiento(String descripcion, int sesiones, int duracion) {
        setDescripcion(descripcion);
        setSesiones(sesiones);
        setDuracion(duracion);
    }

    public Tratamiento(int id, String descripcion, int sesiones, int duracion) {
        this(descripcion, sesiones, duracion);
        setId(id);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El id no puede ser negativo.");
        }
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía.");
        }
        this.descripcion = descripcion.trim();
    }

    public int getSesiones() {
        return sesiones;
    }

    public void setSesiones(int sesiones) {
        if (sesiones < 1 || sesiones > 12) {
            throw new IllegalArgumentException("Las sesiones deben ser un número entero entre 1 y 12.");
        }
        this.sesiones = sesiones;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        if (duracion <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor que cero.");
        }
        this.duracion = duracion;
    }

    public abstract double calcularCosto();

    public double getCosto() {
        return calcularCosto();
    }

    public abstract String getTipo();

    public abstract String getDetalle();

    @Override
    public String toString() {
        return "Descripción: " + descripcion + " | Sesiones: " + sesiones + " | Duración: " + duracion + " min";
    }
}
