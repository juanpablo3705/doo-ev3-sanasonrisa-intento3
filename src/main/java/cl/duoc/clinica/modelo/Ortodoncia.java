package cl.duoc.clinica.modelo;

/**
 * Tratamiento de ortodoncia que ofrece la clínica. Participa en el programa de financiamiento.
 * Costo: base $85.000; si no cuenta con plan dental previo, recargo del 15%.
 */
public class Ortodoncia extends Tratamiento implements Financiable {

    private static final double COSTO_BASE = 85000;
    private static final double RECARGO_SIN_PLAN = 0.15;

    private String tipoBrackets;
    private boolean planDentalPrevio;
    private boolean financiamientoActivo;

    public Ortodoncia() {
    }

    public Ortodoncia(String descripcion, int sesiones, int duracion,
                      String tipoBrackets, boolean planDentalPrevio,
                      boolean financiamientoActivo) {
        super(descripcion, sesiones, duracion);
        setTipoBrackets(tipoBrackets);
        setPlanDentalPrevio(planDentalPrevio);
        setFinanciamientoActivo(financiamientoActivo);
    }

    public Ortodoncia(int id, String descripcion, int sesiones, int duracion,
                      String tipoBrackets, boolean planDentalPrevio,
                      boolean financiamientoActivo) {
        this(descripcion, sesiones, duracion, tipoBrackets, planDentalPrevio, financiamientoActivo);
        setId(id);
    }

    public String getTipoBrackets() {
        return tipoBrackets;
    }

    public void setTipoBrackets(String tipoBrackets) {
        if (tipoBrackets == null || tipoBrackets.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de brackets no puede estar vacío.");
        }
        this.tipoBrackets = tipoBrackets.trim();
    }

    public boolean isPlanDentalPrevio() {
        return planDentalPrevio;
    }

    public void setPlanDentalPrevio(boolean planDentalPrevio) {
        this.planDentalPrevio = planDentalPrevio;
    }

    @Override
    public boolean tieneFinanciamientoActivo() {
        return financiamientoActivo;
    }

    @Override
    public void setFinanciamientoActivo(boolean financiamientoActivo) {
        this.financiamientoActivo = financiamientoActivo;
    }

    @Override
    public double calcularCosto() {
        if (!planDentalPrevio) {
            return COSTO_BASE + COSTO_BASE * RECARGO_SIN_PLAN;
        }
        return COSTO_BASE;
    }

    @Override
    public String getTipo() {
        return "Ortodoncia";
    }

    @Override
    public String getDetalle() {
        String estadoPlan = planDentalPrevio ? "con plan previo" : "sin plan previo";
        String estadoFinanciamiento = financiamientoActivo ? "financiada" : "sin financ.";
        return "Brackets " + tipoBrackets + " (" + estadoPlan + ", " + estadoFinanciamiento + ")";
    }
}
