package org.techhub.Services;

import java.util.List;

import org.techhub.Model.EventModel;
import org.techhub.Repository.EventRepoImpl;
import org.techhub.Repository.EventRepository;

public class EventServiceImpl implements EventService{

	EventRepository eventRepo = new EventRepoImpl();
	@Override
	public boolean isAddEvent(EventModel model) {
		
		return eventRepo.isAddEvent(model);
	}
	@Override
	public List<EventModel> getAllEvents() {
		
		return eventRepo.getAllEvents();
	}
	
	@Override
	public EventModel getEventById(int eventId) {
		// TODO Auto-generated method stub
		return eventRepo.getEventById(eventId);
	}
	@Override
	public boolean updateEvent(EventModel event) {
		// TODO Auto-generated method stub
		return eventRepo.updateEvent(event);
	}
	@Override
	public boolean isDeleteEvent(int eventId) {
		// TODO Auto-generated method stub
		return eventRepo.isDeleteEvent(eventId);
	}
	@Override
	public List<EventModel> getUpcomingEvents() {
		// TODO Auto-generated method stub
		return eventRepo.getUpcomingEvents();
	}
	@Override
	public List<EventModel> searchEventsByName(String name) {
		// TODO Auto-generated method stub
		return eventRepo.searchEventsByName(name);
	}
	

}
