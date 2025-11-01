package Ej2;

interface Almacenamiento {
    void guardar(String nombre, byte[] data);
    byte[] leer(String nombre);
}

class AlmacenamientoLocal implements Almacenamiento {
    public void guardar(String n, byte[] d){ System.out.println("Guardando local: "+n); }
    public byte[] leer(String n){ System.out.println("Leyendo local: "+n); return new byte[0]; }
}

class AlmacenamientoNube implements Almacenamiento {
    public void guardar(String n, byte[] d){ System.out.println("Subiendo a nube: "+n); }
    public byte[] leer(String n){ System.out.println("Descargando de nube: "+n); return new byte[0]; }
}

class GestorArchivos {
    private Almacenamiento store;
    public GestorArchivos(Almacenamiento store){ this.store = store; }
    public void setStore(Almacenamiento store){ this.store = store; } // permite cambiar en runtime
    public void subir(String n, byte[] d){ store.guardar(n,d); }
    public void bajar(String n){ store.leer(n); }
}

class MainStorage {
    public static void main(String[] args) {
        GestorArchivos g = new GestorArchivos(new AlmacenamientoLocal());
        g.subir("informe.pdf", new byte[]{});
        g.setStore(new AlmacenamientoNube());
        g.subir("respaldo.zip", new byte[]{});
    }
}

