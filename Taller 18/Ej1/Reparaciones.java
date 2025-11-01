package Ej1;

interface Reparaciones { void reparar(); }
interface Limpieza { void limpiar(); }

class TecnicoReparaciones implements Reparaciones {
    public void reparar() { System.out.println("Reparando equipo..."); }
}

class PersonalLimpieza implements Limpieza {
    public void limpiar() { System.out.println("Limpiando área..."); }
}

class MultiServicio implements Reparaciones, Limpieza {
    public void reparar() { System.out.println("Multi repara"); }
    public void limpiar() { System.out.println("Multi limpia"); }
}

class MainMant {
    public static void main(String[] args) {
        Reparaciones r = new TecnicoReparaciones();
        Limpieza l = new PersonalLimpieza();
        r.reparar();
        l.limpiar();
        new MultiServicio().reparar();
        new MultiServicio().limpiar();
    }
}

