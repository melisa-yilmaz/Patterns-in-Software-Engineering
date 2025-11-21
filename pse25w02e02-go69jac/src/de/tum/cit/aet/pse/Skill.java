package de.tum.cit.aet.pse;

public class Skill {

	private String skillName = "";

	public Skill(String skillName) {
		this.skillName = skillName;
	}

	public String getSkillName() {
		return skillName;
	}

	public void apply() {
		System.out.println("The skill " + skillName + " was applied");
	}
}
