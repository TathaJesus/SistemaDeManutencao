package br.com.aweb.manutencao.sistema_manutencao.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(of = "id")
@ToString
public class Manutencao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Nome de solicitante é obrigatório!")
    @Size(min = 2, max = 40, message = "Nome de solicitante deve ter no máximo 40 caracteres")
    @Column(length = 40, nullable = false)
    private String solicitante;
    @NotBlank(message = "Descrição é obrigatória!")
    @Size(min = 5, max = 100, message = "A descrição deve ter no máximo 100 caracteres")
    @Column(length = 40, nullable = false)    
    private String descricao;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime horaSolicitacao = LocalDateTime.now();
    @Column(nullable = true)
    private LocalDateTime fimDeSolicitacao;
}
