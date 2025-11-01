package Ej1;

interface ServicioAutenticacion {
    boolean login(String usuario, String clave);
}

class AutenticacionLocalSrv implements ServicioAutenticacion {
    public boolean login(String u, String p){ return "admin".equals(u) && "1234".equals(p); }
}

class AutenticacionOAuthSrv implements ServicioAutenticacion {
    public boolean login(String u, String p){ return u!=null && p!=null && p.length()>6; }
}

class GestorAutenticacion {
    private final ServicioAutenticacion servicio;
    public GestorAutenticacion(ServicioAutenticacion servicio){ this.servicio = servicio; }
    public boolean autenticar(String u, String p){ return servicio.login(u,p); }
}

class MainAuth {
    public static void main(String[] args) {
        GestorAutenticacion g1 = new GestorAutenticacion(new AutenticacionLocalSrv());
        System.out.println(g1.autenticar("admin","1234"));
        GestorAutenticacion g2 = new GestorAutenticacion(new AutenticacionOAuthSrv());
        System.out.println(g2.autenticar("sebas","secretoLargo"));
    }
}

