package cl.edu.hotelmanager.model;
public final class Superior extends Habitacion {
    private final boolean vistaAlMar;
    public Superior(long id,String codigo,int numero,Piso piso,int capacidad,boolean vistaAlMar){
        super(id,codigo,numero,piso,capacidad);this.vistaAlMar=vistaAlMar;
    }
    public boolean isVistaAlMar(){return vistaAlMar;}
    @Override public String getTipo(){return "Superior";}
    @Override public String getCaracteristica(){return "Vista al mar: " + (vistaAlMar?"Sí":"No");}
    @Override public long calcularTarifaNoche(){return vistaAlMar?86250:75000;}
}
