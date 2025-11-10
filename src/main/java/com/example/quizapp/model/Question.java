package com.example.quizapp.model;

import jakarta.persistence.*;
import java.util.List;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Question {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String text;
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Choice> choices;
    private int correctIndex; // index of correct choice in list
}
