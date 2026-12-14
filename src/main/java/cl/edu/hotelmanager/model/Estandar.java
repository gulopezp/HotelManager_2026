package cl.edu.hotelmanager.model;
public final class Estandar extends Habitacion {
    private final boolean aireAcondicionado;
    public Estandar(long id,String codigo,int numero,Piso piso,int capacidad,boolean aireAcondicionado){
        super(id,codigo,numero,piso,capacidad);this.aireAcondicionado=aireAcondicionado;
    }
    public boolean isAireAcondicionado(){return aireAcondicionado;}
    @Override public String getTipo(){return "Estándar";}
    @Override public String getCaracteristica(){return "Aire acondicionado: " + (aireAcondicionado?"Sí":"No");}
    @Override public long calcularTarifaNoche(){return aireAcondicionado?49500:45000;}
}
