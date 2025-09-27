package com.demo.demo.model;

import java.time.Instant;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity // 1. Diz que esta classe representa uma tabela no banco de dados
@Table(name = "users") // Define o nome da tabela (boa prática)
@Data
public class User {

    @Id // 2. Marca o 'id' como a chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 3. O banco de dados vai gerar o ID automaticamente
    private Long id;

    @NotBlank(message = "username é obrigatório")
    private String username;

    @CreationTimestamp // 4. MÁGICA: Preenche com a data de criação automaticamente!
    @Column(updatable = false) // Esta coluna não deve ser atualizada depois de criada
    private Instant createdAt;

    @UpdateTimestamp // 5. MÁGICA: Preenche/Atualiza com a data da última modificação!
    private Instant updatedAt;

    // Getters e Setters (pode deixar como estavam)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}