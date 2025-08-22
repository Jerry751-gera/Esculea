package com.mx.Escuela.DAO;



import org.springframework.data.repository.CrudRepository;

import com.mx.Escuela.Dominio.Alumno;

public interface AlumnoDAO extends CrudRepository<Alumno, Integer>{
	
	
}
