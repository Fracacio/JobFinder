package br.com.scyphus.api.domain.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "job_match")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode(of = "id")
public class JobMatch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "resume_id", nullable = false)
    private Resume resume;

    @ManyToOne
    @JoinColumn(name = "job_id", nullable = false)
    private Job job;
}
