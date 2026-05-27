package org.example.session_practice.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.session_practice.model.constant.Status;

@Entity
@Table(name = "materials")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Material {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    private String name ;
    private String category ;
    private int quantity ;
    private Status status ;
    private boolean is_deleted ;
}
