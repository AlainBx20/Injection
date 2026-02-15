package com.esprit.Dependency.tpDependencyInjection.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import com.esprit.Dependency.tpDependencyInjection.dao.IToDoDao;

@Service
public class ToDoService {

	@Autowired
	@Qualifier("toDoDao2")
	private IToDoDao toDo;

	public List<String> getCoursesList() {
		return toDo.getCoursesList();
	}
}
