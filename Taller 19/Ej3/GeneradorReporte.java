package Ej3;

interface GeneradorReporte {
    byte[] generar(String titulo, String contenido);
}

class ReportePDF implements GeneradorReporte {
    public byte[] generar(String t, String c){
        System.out.println("Generando PDF: "+t); return new byte[0];
    }
}

class ReporteExcel implements GeneradorReporte {
    public byte[] generar(String t, String c){
        System.out.println("Generando Excel: "+t); return new byte[0];
    }
}

class GestorReportes {
    private final GeneradorReporte generador;
    public GestorReportes(GeneradorReporte generador){ this.generador = generador; }
    public void exportar(String t, String c){ generador.generar(t,c); }
}

class MainReportes {
    public static void main(String[] args) {
        new GestorReportes(new ReportePDF()).exportar("Ventas Q3","contenido...");
        new GestorReportes(new ReporteExcel()).exportar("Inventario","contenido...");
    }
}

