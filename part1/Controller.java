package part1;

import part2.AcademicStaffMembers;
import part3.Students;


public class Controller {
	
	public Controller(Role role) {

        if(role == Role.ACADEMIC_STAFF_MEMBER){ AcademicStaffMembers academicStaffMembers = new AcademicStaffMembers(); }

        else if(role == Role.STUDENT) { Students students = new Students(); }
    }
}