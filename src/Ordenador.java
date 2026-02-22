public class Ordenador {
    private String IP;
    private String Username;

    public String getIP() {
        return IP;
    }

    public String getUsername() {
        return Username;
    }

    public Ordenador(String IP, String username) {
        this.IP = IP;
        Username = username;
    }
}
