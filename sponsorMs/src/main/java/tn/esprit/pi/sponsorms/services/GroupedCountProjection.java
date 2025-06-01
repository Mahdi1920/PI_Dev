package tn.esprit.pi.sponsorms.services;

public interface GroupedCountProjection {
	String get_id();      // e.g., "status", "month", "year", "eventType", etc.
	long getCount();      // aggregated count
}