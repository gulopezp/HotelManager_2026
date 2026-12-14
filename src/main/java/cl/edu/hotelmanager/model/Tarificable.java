package cl.edu.hotelmanager.model;
public interface Tarificable {
    long calcularTarifaNoche();
    default long calcularTotal(long noches) {
        if(noches < 1) throw new IllegalArgumentException("La estadía debe durar al menos una noche.");
        return Math.multiplyExact(calcularTarifaNoche(), noches);
    }
    default long calcularTotal(long noches, int descuentoPorcentaje) {
        if(descuentoPorcentaje < 0 || descuentoPorcentaje > 100)
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100.");
        return Math.multiplyExact(calcularTotal(noches), (100L - descuentoPorcentaje))/100;
    }
}
