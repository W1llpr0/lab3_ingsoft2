package ejercicio03_singleton;

public enum NetworkConfig {
    INSTANCE;

    private String server = "localhost";

    public String getServer() {
        return server;
    }

    public void setServer(String server) {
        this.server = server;
    }
}
