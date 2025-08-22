package com.mx.Escuela.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Escuela.Dominio.Alumno;
import com.mx.Escuela.Service.Implementacion;

@RestController
@RequestMapping(path = "AlumnoWS")
@CrossOrigin

public class AlumnoWS {

	@Autowired
	Implementacion imp;

	// http://localhost:9030/AlumnoWS/listar
	@GetMapping("listar")
	public ResponseEntity<?> listar() {
		return ResponseEntity.status(HttpStatus.CREATED).body(imp.listar());
	}

	// http://localhost:9030/AlumnoWS/guardar
	@PostMapping("guardar")
	public ResponseEntity<?> guardar(@RequestBody Alumno alumno) {
		imp.guardar(alumno);
		String respuesta = "Save Exitosa!";
		return new ResponseEntity<String>(respuesta, HttpStatus.OK);
	}

	// http://localhost:9030/AlumnoWS/editar
	@PutMapping("editar")
	public ResponseEntity<?> editar(@RequestBody Alumno alumno) {
		imp.editar(alumno);
		String respuesta = "Update Exitosa!";
		return new ResponseEntity<String>(respuesta, HttpStatus.OK);
	}

	// http://localhost:9030/AlumnoWS/eliminar
	@DeleteMapping("eliminar")
	public ResponseEntity<?> eliminar(@RequestBody Alumno alumno) {
		imp.eliminar(alumno);
		String respuesta = "Delete Exitosa!";
		return new ResponseEntity<String>(respuesta, HttpStatus.OK);
	}

	// http://localhost:9030/AlumnoWS/buscar
	@GetMapping("buscar")
	public ResponseEntity<?> buscar(@RequestBody Alumno alumno) {
		return ResponseEntity.status(HttpStatus.CREATED).body(imp.buscar(alumno));
	}

}
