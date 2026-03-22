package com.movie.book.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
public class Movie {
	@Id
	@GeneratedValue
    private Long movieId;
    private String name;
    
    public Movie(String name) {
    	this.name=name;
    }
   // @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
    //private List<Show> shows;
}
