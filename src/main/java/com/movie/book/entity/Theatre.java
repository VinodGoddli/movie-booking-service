package com.movie.book.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Theatre {
	@Id
	@GeneratedValue
    private Long theatreId;
    private String name;
    private String city;
    
    public Theatre(String name, String city) {
    	this.name=name;
    	this.city=city;
    }
   // @OneToMany(mappedBy = "theatre", cascade = CascadeType.ALL)
   // private List<Show> shows;

}
