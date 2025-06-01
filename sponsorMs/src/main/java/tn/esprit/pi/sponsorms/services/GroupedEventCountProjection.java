package tn.esprit.pi.sponsorms.services;

public interface GroupedEventCountProjection {
		String getTitle(); // via alias dans $project
		Long getCount();
}
