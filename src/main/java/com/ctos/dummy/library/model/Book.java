package com.ctos.dummy.library.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by  : Mahbub
 * Date        : 11/24/2025
 * Project     : library
 * File        : Book
 */
@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@AttributeOverride(name = "id", column = @Column(name = "book_id"))
public class Book extends BaseEntity {

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer bookId;

    @Column(nullable = false)
    private String bookName;

    @ManyToMany(mappedBy = "books")
    @ToString.Exclude
    private List<Aisle> aisles = new ArrayList<>();
}
