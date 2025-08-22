package com.mx.Escuela.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.Escuela.DAO.AlumnoDAO;
import com.mx.Escuela.Dominio.Alumno;

@Service

public class Implementacion implements Metodos {

	@Autowired
	private AlumnoDAO alumnoDAO;

	@Override
	public void guardar(Alumno alumno) {
		// TODO Auto-generated method stub

		alumnoDAO.save(alumno);
	}

	@Override
	public void editar(Alumno alumno) {
		// TODO Auto-generated method stub
		alumnoDAO.save(alumno);
	}

	@Override
	public void eliminar(Alumno alumno) {
		// TODO Auto-generated method stub
		alumnoDAO.delete(alumno);
	}

	@Override
	public Alumno buscar(Alumno alumno) {
		// TODO Auto-generated method stub
		return alumnoDAO.findById(alumno.getId()).orElse(null);

	}

	@Override
	public List<Alumno> listar() {
		// Convierte el Iterable<Alumno> a un Stream y luego a una List
		return (List<Alumno>) alumnoDAO.findAll();

	}

}
