package cl.cumbreoutdoors.model;

public abstract class EquipoArriendo {
    private String codigo;
    private String marca;
    private int diasArriendo;
    private int garantia;
    private String estado; // "Reservado", "En uso", "Devuelto", "Revisado"
    private Excursionista excursionista;

    public EquipoArriendo(String codigo, String marca, int diasArriendo, int garantia, String estado, Excursionista excursionista) {
        setCodigo(codigo);
        setMarca(marca);
        setDiasArriendo(diasArriendo);
        setGarantia(garantia);
        setEstado(estado);
        setExcursionista(excursionista);
    }

    public abstract String getTipo();

    public abstract double calcularValorArriendo();

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código no puede estar vacío.");
        }
        this.codigo = codigo.trim().toUpperCase();
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("La marca no puede estar vacía.");
        }
        this.marca = marca.trim();
    }

    public int getDiasArriendo() {
        return diasArriendo;
    }

    public void setDiasArriendo(int diasArriendo) {
        if (diasArriendo <= 0) {
            throw new IllegalArgumentException("Los días de arriendo deben ser mayores a cero.");
        }
        this.diasArriendo = diasArriendo;
    }

    public int getGarantia() {
        return garantia;
    }

    public void setGarantia(int garantia) {
        if (garantia < 0) {
            throw new IllegalArgumentException("La garantía no puede ser negativa.");
        }
        this.garantia = garantia;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || estado.trim().isEmpty()) {
            throw new IllegalArgumentException("El estado no puede estar vacío.");
        }
        this.estado = estado.trim();
    }

    public Excursionista getExcursionista() {
        return excursionista;
    }

    public void setExcursionista(Excursionista excursionista) {
        if (excursionista == null) {
            throw new IllegalArgumentException("Debe asociar un excursionista.");
        }
        this.excursionista = excursionista;
    }
}
