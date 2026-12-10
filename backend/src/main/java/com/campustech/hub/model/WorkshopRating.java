package com.campustech.hub.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "workshop_rating",
        indexes = @Index(name = "idx_workshop_rating_workshop", columnList = "workshop_id"))
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class WorkshopRating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "workshop_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_workshop_rating_workshop"))
    private Workshop workshop;

}





 // crear una entidad con id,
 //score (Integer), comment (String, máximo 200 caracteres)
 // y relación @ManyToOne con Workshop y User.