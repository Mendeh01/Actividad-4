package Ej3;

interface Conducible { void conducir(); }
interface TransportadorMercancias { void cargarMercancia(double kg); }

class Auto implements Conducible {
    public void conducir(){ System.out.println("Conduciendo auto"); }
}

class Camion implements Conducible, TransportadorMercancias {
    public void conducir(){ System.out.println("Conduciendo camión"); }
    public void cargarMercancia(double kg){ System.out.println("Cargando "+kg+" kg"); }
}

class MainVehiculos {
    public static void main(String[] args) {
        Conducible c1 = new Auto();
        Conducible c2 = new Camion();
        c1.conducir();
        c2.conducir();
        ((TransportadorMercancias)c2).cargarMercancia(1200);
    }
}

