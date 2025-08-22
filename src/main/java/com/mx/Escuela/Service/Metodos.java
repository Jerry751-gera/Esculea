package com.mx.Escuela.Service;

import java.util.List;

import com.mx.Escuela.Dominio.Alumno;

public interface Metodos {

	void guardar(Alumno alumno);

	void editar(Alumno alumno);

	void eliminar(Alumno alumno);

	Alumno buscar(Alumno alumno);

	List<Alumno> listar();

}
