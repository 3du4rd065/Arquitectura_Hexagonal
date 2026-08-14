package com.sena.examenes.infrastructure.adapter.out.persistence;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;


@Entity
@Table(name = "usuarios")
public class UsuarioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String username;
    @Column(nullable = false)
    private String email;
    @Column(nullable = false)
    private boolean activo;
    public UsuarioEntity() {
// Constructor vacio: lo exige Hibernate para reconstruir objetos
    }
    public UsuarioEntity(Long id, String username, String email, boolean activo) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.activo = activo;
    }
    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public boolean isActivo() { return activo; }

    // Agregar dentro de UsuarioEntity.java (import Set, HashSet,
// ManyToMany, JoinTable, JoinColumn arriba del archivo):
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "usuario_rol",
            joinColumns = @JoinColumn(name = "usuario_id"),
            inverseJoinColumns = @JoinColumn(name = "rol_id")
    )
    private Set<RolEntity> roles = new HashSet<>();
    public Set<RolEntity> getRoles() { return roles; }
    public void setRoles(Set<RolEntity> roles) { this.roles = roles; }
}