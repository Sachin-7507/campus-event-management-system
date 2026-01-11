package org.techhub.Repository;

import java.util.List;

import org.techhub.Model.EventModel;

public interface EventRepository {
	public boolean isAddEvent(EventModel model);
	public List<EventModel> getAllEvents();
	public EventModel getEventById(int eventId);

	public boolean updateEvent(EventModel event);
	public boolean isDeleteEvent(int eventId);
	public List<EventModel> getUpcomingEvents();
	List<EventModel> searchEventsByName(String name);
}
