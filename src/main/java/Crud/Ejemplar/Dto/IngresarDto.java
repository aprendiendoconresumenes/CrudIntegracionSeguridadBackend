package Crud.Ejemplar.Dto;

public class IngresarDto {
    
    String email,nombre,contrasena;

    public IngresarDto() {
    }

    public IngresarDto(String email, String nombre, String contrasena) {
        this.email = email;
        this.nombre = nombre;
        this.contrasena = contrasena;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    @Override
    public String toString() {
        return "IngresarDto{" + "email=" + email + ", nombre=" + nombre + ", contrasena=" + contrasena + '}';
    }
   
    
}
