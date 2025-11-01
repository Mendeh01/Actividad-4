package Ej1;

interface MantenimientoX {
    void reparar();
    void limpiar();
}

class TecnicoReparacionesX implements MantenimientoX {
    public void reparar() { System.out.println("Reparando equipo..."); }
    public void limpiar() { /* no aplica -> método inútil */ }
}

class PersonalLimpiezaX implements MantenimientoX {
    public void reparar() { /* no aplica -> método inútil */ }
    public void limpiar() { System.out.println("Limpiando área..."); }
}

