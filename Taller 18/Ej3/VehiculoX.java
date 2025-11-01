package Ej3;

interface VehiculoX {
    void conducir();
    void cargarMercancia(double kg);
}

class AutoX implements VehiculoX {
    public void conducir(){ System.out.println("Conduciendo auto"); }
    public void cargarMercancia(double kg){ /* no aplica */ }
}

