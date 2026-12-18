package cl.cumbreoutdoors.model;

public class CarpaExpedicion extends EquipoArriendo {
    private int capacidadPersonas;
    private String resistenciaClimatica; // "3 Estaciones", "4 Estaciones"

    public CarpaExpedicion(String codigo, String marca, int diasArriendo, int garantia, String estado,
                           Excursionista excursionista, int capacidadPersonas, String resistenciaClimatica) {
        super(codigo, marca, diasArriendo, garantia, estado, excursionista);
        setCapacidadPersonas(capacidadPersonas);
        setResistenciaClimatica(resistenciaClimatica);
    }

    @Override
    public String getTipo() {
        return "CarpaExpedicion";
    }

    @Override
    public double calcularValorArriendo() {
        double tarifaDiaria = 15000.0;
        if ("4 Estaciones".equalsIgnoreCase(resistenciaClimatica)) {
            tarifaDiaria *= 1.20;
        }
        return tarifaDiaria * getDiasArriendo();
    }

    public int getCapacidadPersonas() {
        return capacidadPersonas;
    }

    public void setCapacidadPersonas(int capacidadPersonas) {
        if (capacidadPersonas <= 0) {
            throw new IllegalArgumentException("La capacidad de personas debe ser mayor a cero.");
        }
        this.capacidadPersonas = capacidadPersonas;
    }

    public String getResistenciaClimatica() {
        return resistenciaClimatica;
    }

    public void setResistenciaClimatica(String resistenciaClimatica) {
        if (resistenciaClimatica == null || resistenciaClimatica.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe indicar la resistencia climática.");
        }
        this.resistenciaClimatica = resistenciaClimatica.trim();
    }
}
