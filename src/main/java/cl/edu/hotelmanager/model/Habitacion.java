package cl.edu.hotelmanager.model;
public abstract class Habitacion implements Tarificable {
    private final long id;
    private final String codigo;
    private final int numero;
    private final Piso piso;
    private final int capacidad;
    protected Habitacion(long id, String codigo, int numero, Piso piso, int capacidad) {
        if(codigo == null || codigo.isBlank()) throw new IllegalArgumentException("Código obligatorio.");
        if(numero < 1 || capacidad < 1) throw new IllegalArgumentException("Número y capacidad deben ser positivos.");
        if(piso == null) throw new IllegalArgumentException("Piso obligatorio.");
        this.id=id; this.codigo=codigo.trim(); this.numero=numero;this.piso=piso;this.capacidad=capacidad;
    }
    public long getId(){return id;}
    public String getCodigo(){return codigo;}
    public int getNumero(){return numero;}
    public Piso getPiso(){return piso;}
    public int getCapacidad(){return capacidad;}
    public abstract String getTipo();
    public abstract String getCaracteristica();
    @Override public String toString(){return codigo + " | " + getTipo() + " | piso " + piso.getNumero() + " | $" + calcularTarifaNoche();}
}
