package Crud.Ejemplar.Entity;

import Crud.Ejemplar.Enums.RolDelUsuario;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;

@Entity
public class Usuario {
    
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    
    String email,nombre,contrasena;
    
    RolDelUsuario rol;
    
    @Lob
    @Column(columnDefinition ="longblob")
    byte[] img ;

    public Usuario() {
    }

    public Usuario(Long id, String email, String nombre, String contrasena, RolDelUsuario rol, byte[] img) {
        this.id = id;
        this.email = email;
        this.nombre = nombre;
        this.contrasena = contrasena;
        this.rol = rol;
        this.img = img;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public RolDelUsuario getRol() {
        return rol;
    }

    public void setRol(RolDelUsuario rol) {
        this.rol = rol;
    }

    public byte[] getImg() {
        return img;
    }

    public void setImg(byte[] img) {
        this.img = img;
    }

    @Override
    public String toString() {
        return "Usuario{" + "id=" + id + ", email=" + email + ", nombre=" + nombre + ", contrasena=" + contrasena + ", rol=" + rol + ", img=" + img + '}';
    }

    
}
