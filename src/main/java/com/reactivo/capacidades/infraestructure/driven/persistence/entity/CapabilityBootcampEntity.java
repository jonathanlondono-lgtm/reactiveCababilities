package com.reactivo.capacidades.infraestructure.driven.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "capability_bootcamp")
public class CapabilityBootcampEntity {

    @Id
    private UUID id;

    @Column("capability_id")
    private UUID capabilityId;

    @Column("bootcamp_id")
    private UUID bootcampId;
}