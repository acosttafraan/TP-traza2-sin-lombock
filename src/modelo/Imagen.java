package modelo;

public class Imagen {
    private String url;

    public Imagen(String url) {
        this.url = url;
    }

    public String getUrl() { return url; }

    @Override
    public String toString() {
        return "Imagen{url='" + url + "'}";
    }
}
