package cl.duoc.clinica.modelo;

/**
 * Tratamiento de implante dental que ofrece la clínica.
 * Costo: base $350.000; si incluye corona de porcelana, recargo del 20%.
 */
public class Implante extends Tratamiento {

    private static final double COSTO_BASE = 350000;
    private static final double RECARGO_CORONA_PORCELANA = 0.20;

    private boolean coronaPorcelana;

    public Implante() {
    }

    public Implante(String descripcion, int sesiones, int duracion, boolean coronaPorcelana) {
        super(descripcion, sesiones, duracion);
        setCoronaPorcelana(coronaPorcelana);
    }

    public Implante(int id, String descripcion, int sesiones, int duracion, boolean coronaPorcelana) {
        this(descripcion, sesiones, duracion, coronaPorcelana);
        setId(id);
    }

    public boolean isCoronaPorcelana() {
        return coronaPorcelana;
    }

    public void setCoronaPorcelana(boolean coronaPorcelana) {
        this.coronaPorcelana = coronaPorcelana;
    }

    @Override
    public double calcularCosto() {
        if (coronaPorcelana) {
            return COSTO_BASE + COSTO_BASE * RECARGO_CORONA_PORCELANA;
        }
        return COSTO_BASE;
    }

    @Override
    public String getTipo() {
        return "Implante";
    }

    @Override
    public String getDetalle() {
        return coronaPorcelana ? "Con corona de porcelana" : "Sin corona de porcelana";
    }
}
