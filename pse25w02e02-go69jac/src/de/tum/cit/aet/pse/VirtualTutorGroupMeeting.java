package de.tum.cit.aet.pse;
import java.net.URL;

public class VirtualTutorGroupMeeting extends TutorGroupMeeting {


	private final URL url;

	public VirtualTutorGroupMeeting(TimeSlot timeSlot, TutorGroup tutorGroup, Skill skillToPractice, URL url) {
		super(timeSlot, tutorGroup, skillToPractice);
		this.url = url;
	}

	public URL getUrl() {
		return url;
	}


	protected void greet() {
		Student tutor = getTutorGroup().getTutor();

		tutor.say("Welcome to the virtual tutor meeting :)");
		tutor.say("Thank you for joining using " + url.toString() + " today.");
		tutor.say("Please turn on your cameras.");
	}


	protected void remindingSchedule() {
		Student tutor = getTutorGroup().getTutor();

		tutor.say("By the way I wanted to remind you this meeting happens regularly online on "
				+ getTimeSlot().getDayOfWeek() + " starting at " + getTimeSlot().getStartTime() + " and finishing at "
				+ getTimeSlot().getEndTime() + ", you can join it with the link " + url + ".");

	}


	protected void sayingGoodbye() {
		Student tutor = getTutorGroup().getTutor();

		tutor.say("Thank you that you have participated using the " + url + " today.");
		tutor.say("See you next time!");
	}

}
