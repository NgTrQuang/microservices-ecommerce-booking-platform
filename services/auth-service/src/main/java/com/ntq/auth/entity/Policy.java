package com.ntq.auth.entity;

import jakarta.persistence.*;
import lombok.*;

import com.ntq.auth.enums.PolicyCode;

@Entity
@Table(
    name = "policies",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "code")
    },
    indexes = {
        @Index(name = "idx_policies_code", columnList = "code")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Policy extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 100)
    private PolicyCode code;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 255)
    private String description;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String expression;
}