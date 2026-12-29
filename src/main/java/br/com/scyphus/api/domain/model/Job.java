package br.com.scyphus.api.domain.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "job")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode(of = "id")
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String company;
    private String job_name;
    private Type type;
    private String requirements;
}
