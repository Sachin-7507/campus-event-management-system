package org.techhub.Repository;

import java.util.ArrayList;
import java.util.List;

import org.techhub.Model.EventModel;

import DBConfig.DBInitialize;

public class EventRepoImpl extends DBInitialize implements EventRepository{

	@Override
	public boolean isAddEvent(EventModel model) {
		try {
			stmt = conn.prepareStatement("insert into campuseventdb (name, eventdate, venue, capacity ) values(?,?,?,?)");
			stmt.setString(1, model.getName());
			stmt.setString(2, model.getEventdate());
			stmt.setString(3, model.getVenue());
			stmt.setInt(4, model.getCapacity());
			int value= stmt.executeUpdate();
			return value>0? true: false;
		}
		catch(Exception ex) {
			System.out.println("Error is"+ex);
		}
		return false;
	}

	@Override
	public List<EventModel> getAllEvents() {
		List<EventModel> eventList = new ArrayList<>();
		try {
			stmt = conn.prepareStatement("select * from campuseventdb");
			rs=stmt.executeQuery();
			
			
			while(rs.next()) {
				EventModel model=new EventModel();
				model.setEventid(rs.getInt(1));
				model.setName(rs.getString(2));
				model.setEventdate(rs.getString(3));
				model.setVenue(rs.getString(4));
				model.setCapacity(rs.getInt(5));
				eventList.add(model);
			}
				
		}
		catch(Exception ex) {
			System.out.println("Error is"+ex);
		}
		return eventList;
	}
	
	
	@Override
	public EventModel getEventById(int eventId) {
		try {
			stmt=conn.prepareStatement("select * from campuseventdb where eventid=?");
			stmt.setInt(1, eventId);
			rs=stmt.executeQuery();
			
			if(rs.next()) {
				EventModel model=new EventModel();
				
				model.setEventid(rs.getInt(1));
				model.setName(rs.getString(2));
				model.setEventdate(rs.getString(3));
				model.setVenue(rs.getString(4));
				model.setCapacity(rs.getInt(5));

				return model;
				
				
			}
		}
		catch(Exception ex) {
			System.out.println("Error is"+ex);
		}
		return null;
	}

	@Override
	public boolean updateEvent(EventModel model) {
		try {
			stmt = conn.prepareStatement("update campuseventdb set name=?, eventdate=?, venue=?, capacity=?  where eventid=?");
			
			
			stmt.setString(1, model.getName());
			stmt.setString(2, model.getEventdate());
			stmt.setString(3, model.getVenue());
			stmt.setInt(4, model.getCapacity());
			stmt.setInt(5, model.getEventid());
			int value=stmt.executeUpdate();
			
			return value>0?true:false;
		}
		catch(Exception ex) {
			System.out.println("Error is"+ex);
		}
		return false;
	}

	@Override
	public boolean isDeleteEvent(int eventId) {
	    try {
	    	stmt=conn.prepareStatement("delete from campuseventdb where eventid=?");
	        stmt.setInt(1, eventId);
	        int value = stmt.executeUpdate();
	        System.out.println("Deleted rows: " + value);
	        return value > 0?true:false;
	    } catch(Exception ex) {
	        System.out.print("Error is"+ex);
	    }
	    return false;
	}

	@Override
	public List<EventModel> getUpcomingEvents() {
		List<EventModel> upcomEvent = new ArrayList<>();
		try {
			 stmt = conn.prepareStatement( "select * from campuseventdb where eventdate > CURDATE()");
			 rs = stmt.executeQuery();
			 
			 while(rs.next()) {
				 EventModel em = new EventModel();
				 em.setEventid(rs.getInt(1));
				 em.setName(rs.getString(2));
				 em.setEventdate(rs.getString(3));
				 em.setVenue(rs.getString(4));
				 em.setCapacity(rs.getInt(5));
				 upcomEvent.add(em);
			 }
		}
		catch(Exception ex) {
			System.out.println("Error is "+ex);
		}
		return upcomEvent;
	}

	@Override

	public List<EventModel> searchEventsByName(String name) {
	    List<EventModel> events = new ArrayList<>();
	    try {
	        String sql = "SELECT * FROM campuseventdb WHERE name LIKE ?";
	        stmt = conn.prepareStatement(sql);
	        stmt.setString(1, "%" + name + "%");
	        rs = stmt.executeQuery();

	        while (rs.next()) {
	            EventModel e = new EventModel();
	            e.setEventid(rs.getInt("eventid"));
	            e.setName(rs.getString("name"));
	            e.setEventdate(rs.getString("eventdate"));
	            e.setVenue(rs.getString("venue"));
	            e.setCapacity(rs.getInt("capacity"));
	            events.add(e);
	        }
	    } catch(Exception ex) {
	        ex.printStackTrace();
	    }
	    return events;
	}




	

}
