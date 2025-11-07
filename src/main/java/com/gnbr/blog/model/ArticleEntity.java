package com.gnbr.blog.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "articles")
@Entity
public class ArticleEntity {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private  String contenu;

    @Column(nullable = false, unique = true, length = 200)
    private String slug;

    @Column(length = 500)
    private  String resume;

    @Column(nullable = false)
    private LocalDateTime dateCreation;

    private LocalDateTime dateModification;

    private LocalDateTime datePublication;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutArticle statutArticle = StatutArticle.BROUILLON;

    @Column(nullable = false)
    private Integer vues = 0;

    
    private UserEntity auteur;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categorie_id")
    private CategoryEntity category;

    @ManyToMany
    @JoinTable(
            name = "articles_tags",
            joinColumns = @JoinColumn(name = "articles_id"),
            inverseJoinColums = @JoinColumn(name = "tag_id")
    )
    private List<TagEntity> tags = new ArrayList<>();

    private List<CommentaireEntity> comments;

    @PrePersist
    public  void onCreate() {
        this.dateCreation = LocalDateTime.now();
        if (vues == null) {
            vues = 0;
        }
    }

    @PreUpdate
    public  void onUpdate() {
        this.dateModification = LocalDateTime.now();
    }

}
