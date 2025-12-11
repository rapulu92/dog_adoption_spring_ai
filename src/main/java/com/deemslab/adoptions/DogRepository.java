package com.deemslab.adoptions;

import org.springframework.data.repository.ListCrudRepository;


public interface DogRepository extends ListCrudRepository<Dog, Integer> {

}