package service;

public class Usuario {

    private Integer idUsuario;
    private String nombre;
    private String extension;
    private String area;

    public Usuario(Integer idUsuario, String nombre, String extension, String area) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.extension = extension;
        this.area = area;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public String getExtension() {
        return extension;
    }

    public String getArea() {
        return area;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }

    public void setArea(String area) {
        this.area = area;
    }
}
