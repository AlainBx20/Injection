package com.esprit.Dependency.tpDependencyInjection.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.esprit.Dependency.tpDependencyInjection.services.ToDoService;

@Component
public class ToDoController {

	@Autowired 
	private ToDoService toDoService;

	public List<String> getCoursesList() {
		return toDoService.getCoursesList();
	}
}
