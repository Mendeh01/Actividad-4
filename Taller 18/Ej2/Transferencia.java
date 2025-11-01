package Ej2;

interface Transferencia { void transferir(double monto); }
interface Retiro { void retirar(double monto); }
interface PagoFacturas { void pagarFactura(String ref, double monto); }

class BancoBasico implements Transferencia, Retiro {
    public void transferir(double m){ System.out.println("Transferencia "+m); }
    public void retirar(double m){ System.out.println("Retiro "+m); }
}

class PagosPublicos implements PagoFacturas {
    public void pagarFactura(String ref, double m){ System.out.println("Pagando "+ref+" por "+m); }
}

class MainBanco {
    public static void main(String[] args) {
        Transferencia t = new BancoBasico();
        Retiro r = (Retiro) t;
        PagoFacturas p = new PagosPublicos();
        t.transferir(150_000);
        r.retirar(200_000);
        p.pagarFactura("AGUA-2025-10", 80_000);
    }
}

