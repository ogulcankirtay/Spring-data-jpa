package com.oglcnkrty.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "adress")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "description")
    private String description;

    @OneToOne(mappedBy = "address")
//mappedBy kullanılma sebebi ilişkiyi asıl ymbeten kısmın diğer kısım olmasından kaynaklanır.
    private Customer customer;
}
