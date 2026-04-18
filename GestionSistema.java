public class GestionSistema {

    // HU-1: El ID debe tener entre 1 y 10 caracteres
    public boolean validarIDUsuario(String id) {
        if (id == null) return false;
        return id.length() >= 1 && id.length() <= 10;
    }

    // HU-1: La clave debe tener entre 4 y 8 caracteres
    public boolean validarClave(String password) {
        if (password == null) return false;
        return password.length() >= 4 && password.length() <= 8;
    }

    // HU-4 y Corrección DEF-02: Cálculo preciso de liquidación
    // El error era que se sumaba la compensación en lugar de restarla.
    public double calcularLiquidacionFinal(double gastoBase, double compensacion) {
        return gastoBase - compensacion; 
    }
}