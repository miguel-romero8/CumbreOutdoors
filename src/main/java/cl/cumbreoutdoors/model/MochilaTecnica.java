package cl.cumbreoutdoors.model;

public class MochilaTecnica extends EquipoArriendo {
    private int capacidadLitros;
    private boolean incluyeCubreMochila;

    public MochilaTecnica(String codigo, String marca, int diasArriendo, int garantia, String estado,
                          Excursionista excursionista, int capacidadLitros, boolean incluyeCubreMochila) {
        super(codigo, marca, diasArriendo, garantia, estado, excursionista);
        setCapacidadLitros(capacidadLitros);
        setIncluyeCubreMochila(incluyeCubreMochila);
    }

    @Override
    public String getTipo() {
        return "MochilaTecnica";
    }

    @Override
    public double calcularValorArriendo() {
        double tarifaDiaria = 8000.0;
        if (capacidadLitros > 50) {
            tarifaDiaria += 2000.0;
        }
        if (incluyeCubreMochila) {
            tarifaDiaria += 1000.0;
        }
        return tarifaDiaria * getDiasArriendo();
    }

    public int getCapacidadLitros() {
        return capacidadLitros;
    }

    public void setCapacidadLitros(int capacidadLitros) {
        if (capacidadLitros <= 0) {
            throw new IllegalArgumentException("La capacidad en litros debe ser mayor a cero.");
        }
        this.capacidadLitros = capacidadLitros;
    }

    public boolean isIncluyeCubreMochila() {
        return incluyeCubreMochila;
    }

    public void setIncluyeCubreMochila(boolean incluyeCubreMochila) {
        this.incluyeCubreMochila = incluyeCubreMochila;
    }
}