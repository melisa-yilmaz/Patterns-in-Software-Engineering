package de.tum.cit.aet.pse;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public abstract class TutorGroupMeeting {

    public static final int HOMEWORK_PRESENTATIONS_SLOTS = 3;

    private final TimeSlot timeSlot;
    private final TutorGroup tutorGroup;
	private final Skill skillToPractice;

    public TutorGroupMeeting(TimeSlot timeSlot, TutorGroup tutorGroup, Skill skillToPractice) {
		this.timeSlot = timeSlot;
		this.tutorGroup = tutorGroup;
		this.skillToPractice = skillToPractice;
	}

    public TutorGroup getTutorGroup() {
		return tutorGroup;
	}

	public Skill getSkillToPractice() {
		return skillToPractice;
	}

	public TimeSlot getTimeSlot() {
		return timeSlot;
	}

    public void practice() {
        greet();
        homeworkPresentations();
        remindingSchedule();
        groupWork();
        sayingGoodbye();

    }

    protected abstract void greet();
    protected abstract void remindingSchedule();
    protected abstract void sayingGoodbye();

    protected void homeworkPresentations() {
        
        Student tutor = getTutorGroup().getTutor();
        tutor.say("We start with the homework presentation.");

        List<Student> homeworkPresentationCandidates = new ArrayList<>(getTutorGroup().getStudents());

		for (int i = 0; i < HOMEWORK_PRESENTATIONS_SLOTS; i++) {
			if (homeworkPresentationCandidates.isEmpty()) {
				break;
			}
			int randomIndex = ThreadLocalRandom.current().nextInt(homeworkPresentationCandidates.size());
			Student randomStudent = homeworkPresentationCandidates.get(randomIndex);
			randomStudent.presentHomework();
			homeworkPresentationCandidates.remove(randomIndex);
		}

    }

    protected void groupWork() {

        Student tutor = getTutorGroup().getTutor();
        tutor.say("Next is the group work!");

		Skill skill = getSkillToPractice();
		skill.apply();
		for (Student student : getTutorGroup().getStudents()) {
			student.learnSkill(skill);
		}

        tutor.say("Let's have a look at the new homework :)");

    }



}
