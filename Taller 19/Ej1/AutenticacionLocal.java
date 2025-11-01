package Ej1;

class AutenticacionLocal {
    public boolean login(String u, String p){ return "admin".equals(u) && "1234".equals(p); }
}

class GestorAuthMalo {
    private final AutenticacionLocal local = new AutenticacionLocal();
    public boolean autenticar(String u, String p){ return local.login(u,p); }
}
