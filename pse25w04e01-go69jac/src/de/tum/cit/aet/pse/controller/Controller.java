package de.tum.cit.aet.pse.controller;

import de.tum.cit.aet.pse.model.Course;
import de.tum.cit.aet.pse.view.CourseDetailView;
import de.tum.cit.aet.pse.view.CourseListView;

public class Controller {

	private CourseListView courseListView;
	//TODO instantiate and use this CourseDetailView in selectCourse do NOT make this a local variable
	private CourseDetailView courseDetailView;

	//TODO: Implement selectCourse(...)

	public void setCourseListView(CourseListView courseListView) {
		this.courseListView = courseListView;
	}

	//TODO: Implement saveCourse(...). This method should add the course to the list view and notify the observers
	public void saveCourse(Course course) {
		courseListView.addCourse(course);
		course.notifyObservers();
	}

	public void selectCourse(Course course) {
		courseDetailView = new CourseDetailView(this, course); 
		courseDetailView.show();

	}


	

}
