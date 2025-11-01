package Ej2;

interface OperacionBancariaX {
    void transferir(double monto);
    void retirar(double monto);
    void pagarFactura(String ref, double monto);
}

class BancoBasicoX implements OperacionBancariaX {
    public void transferir(double m){ System.out.println("Transferencia "+m); }
    public void retirar(double m){ System.out.println("Retiro "+m); }
    public void pagarFactura(String ref, double m){ /* no aplica */ }
}
