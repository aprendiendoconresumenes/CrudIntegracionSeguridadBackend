package Crud.Ejemplar.Dto;

import Crud.Ejemplar.Enums.RolDelUsuario;
import jakarta.persistence.Column;
import jakarta.persistence.Lob;


public class UsuarioDto {
     
    Long id;
    
    String email,nombre,contrasena;
    
    RolDelUsuario rol;
    
    @Lob
    @Column(columnDefinition ="longblob")
    byte[] img ;

    public UsuarioDto() {
    }

    public UsuarioDto(Long id, String email, String nombre, String contrasena, RolDelUsuario rol, byte[] img) {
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
        StringBuilder sb = new StringBuilder();
        sb.append("UsuarioDto{");
        sb.append("id=").append(id);
        sb.append(", email=").append(email);
        sb.append(", nombre=").append(nombre);
        sb.append(", contrasena=").append(contrasena);
        sb.append(", rol=").append(rol);
        sb.append(", img=").append(img);
        sb.append('}');
        return sb.toString();
    }
    
}
