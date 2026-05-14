package com.example.todo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.todo.model.TodoEntity;
import com.example.todo.repository.TodoRepository;
import com.example.todo.service.TodoService;

@RestController
@RequestMapping("/todo")
public class TodoController {
	@Autowired
	private TodoService todoService;
	
	@GetMapping
	public String getHomePage() {    
		return "Welcome to Home Page";
	}
	
	@PostMapping("/create")
	public ResponseEntity<TodoEntity> saveTask( @RequestBody TodoEntity todo ){
		return new ResponseEntity<>(todoService.createTask(todo),HttpStatus.CREATED);
		
		
	}
	@GetMapping("/select")
	public ResponseEntity<List<TodoEntity>> getTask(){
		return new ResponseEntity<>(todoService.selectTask(),HttpStatus.OK);
	}
	
	@GetMapping("/select/{id}")
	public ResponseEntity<TodoEntity> getTaskbyId(@PathVariable Long id){
		return new ResponseEntity<>(todoService.selectTaskById(id),HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<TodoEntity> editTask(@PathVariable Long id,@RequestBody TodoEntity todo){
		return new ResponseEntity<>(todoService.updateTaskById(id, todo),HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteTask(@PathVariable Long id){
		todoService.deleteTaskById(id);
		return new ResponseEntity<>("Task Deleted",HttpStatus.OK);
	}
	
	

	

}
