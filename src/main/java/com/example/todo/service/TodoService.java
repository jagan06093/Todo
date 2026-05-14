package com.example.todo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.todo.model.TodoEntity;
import com.example.todo.repository.TodoRepository;

@Service
public class TodoService {
	@Autowired
	private TodoRepository todoRepository;
	
	public TodoEntity createTask(TodoEntity todo) {
		return todoRepository.save(todo);
		
	}
	
	public List<TodoEntity> selectTask() {
		return todoRepository.findAll();
	}
	
	public TodoEntity selectTaskById(Long id) {
		return todoRepository.findById(id).orElseThrow(()->new RuntimeException("Task not Found"));
	}
	
	public TodoEntity updateTaskById(Long id,TodoEntity todo) {
		return todoRepository.findById(id)
				.map(updatedtask ->{
					updatedtask.setTaskname(todo.getTaskname());
					updatedtask.setStatus(todo.getStatus());
					return todoRepository.save(updatedtask);
				}).orElseThrow(()->new RuntimeException("Task not Found"));
	}

	public void deleteTaskById(Long id) {
		TodoEntity deletetask = todoRepository.findById(id)
				.orElseThrow(()->new RuntimeException("Task not Found"));
		todoRepository.delete(deletetask);
		     
		    
	}
	
//	public void deleteTaskById(Long id) {
//		todoRepository.findById(id)
//		      .map(task ->{
//		    	  todoRepository.delete(task);
//		    	  return true;
//		      }).orElseThrow(()->new RuntimeException("Task not Found"));
//	}
	
	
	

}
