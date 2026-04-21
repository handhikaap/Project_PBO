package com.project.smartcommunity.model;

import jakarta.persistence.*;
import java.util.List;
import java.util.Set;

// SYARAT OOP: Inheritance (User extends Person)
@Entity
@Table(name = "users")
public class User extends Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // SYARAT DB: Primary Key

    @Column(unique = true, nullable = false)
    private String email;

    // SYARAT DB: Relasi Many-to-Many (Minimal 1)
    @ManyToMany
    @JoinTable(
        name = "user_roles",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles;

    // SYARAT DB: Relasi One-to-Many (1 dari 2 minimal yang disyaratkan)
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<WasteTransaction> riwayatTransaksi;

    // SYARAT OOP: Polymorphism (Method Overriding digunakan secara nyata)
    @Override
    public String dapatkanTipeAkses() {
        return "AKSES_WARGA_STANDAR";
    }

    // Encapsulation (Getter/Setter)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public Set<Role> getRoles() { return roles; }
    public void setRoles(Set<Role> roles) { this.roles = roles; }
}