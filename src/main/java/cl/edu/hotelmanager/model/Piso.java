package cl.edu.hotelmanager.model;
public final class Piso {
    private final long id;
    private final int numero;
    public Piso(long id, int numero) {
        if(numero < 1) throw new IllegalArgumentException("El piso debe ser mayor a cero.");
        this.id=id; this.numero=numero;
    }
    public long getId(){return id;}
    public int getNumero(){return numero;}
    @Override public String toString(){return "Piso " + numero;}
}
