package cl.edu.hotelmanager.model;
public final class Suite extends Habitacion {
    private final boolean jacuzzi;
    public Suite(long id,String codigo,int numero,Piso piso,int capacidad,boolean jacuzzi){
        super(id,codigo,numero,piso,capacidad);this.jacuzzi=jacuzzi;
    }
    public boolean isJacuzzi(){return jacuzzi;}
    @Override public String getTipo(){return "Suite";}
    @Override public String getCaracteristica(){return "Jacuzzi: " + (jacuzzi?"Sí":"No");}
    @Override public long calcularTarifaNoche(){return jacuzzi?180000:150000;}
}
