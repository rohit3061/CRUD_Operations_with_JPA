package com.CRUDusingJPA.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.CRUDusingJPA.Model.Library;

@Repository
public interface LibraryRepository extends CrudRepository<Library, Integer> {

}
