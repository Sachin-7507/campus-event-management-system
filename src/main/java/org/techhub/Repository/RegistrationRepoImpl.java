package org.techhub.Repository;

import java.util.ArrayList;
import java.util.List;

import org.techhub.Model.MyRegistrationEventModel;
import org.techhub.Model.RegistrationModel;
import org.techhub.Model.StudentModel;

import DBConfig.DBInitialize;

public class RegistrationRepoImpl extends DBInitialize implements RegistrationRepository {

	@Override
	public boolean registerStudentToEvent(int studentId, int eventId) {
		try {

			stmt = conn.prepareStatement("SELECT * FROM registration WHERE studentid=? AND eventid=?");
			stmt.setInt(1, studentId);
			stmt.setInt(2, eventId);
			rs = stmt.executeQuery();

			if (rs.next()) {
				return false;
			}

			stmt = conn.prepareStatement("INSERT INTO registration(studentid, eventid, regdate) VALUES(?,?,CURDATE())");

			stmt.setInt(1, studentId);
			stmt.setInt(2, eventId);
			int value = stmt.executeUpdate();
			return value > 0 ? true : false;

		} catch (Exception ex) {
			System.out.println("Error is" + ex);
		}
		return false;
	}

	@Override
	public List<MyRegistrationEventModel> getRegisteredEvent(int studentid) {
		List<MyRegistrationEventModel> regList = new ArrayList<>();

		try {
			stmt = conn.prepareStatement(
					"SELECT r.regid, e.eventid, e.name, e.eventdate, e.venue, r.regdate " + "FROM registration r "
							+ "INNER JOIN campuseventdb e ON r.eventid = e.eventid " + "WHERE r.studentid = ?");
			stmt.setInt(1, studentid);
			rs = stmt.executeQuery();

			while (rs.next()) {
				MyRegistrationEventModel m = new MyRegistrationEventModel();
				m.setRegid(rs.getInt("regid"));
				m.setEventid(rs.getInt("eventid"));
				m.setEventName(rs.getString("name"));
				m.setEventDate(rs.getString("eventdate"));
				m.setVenue(rs.getString("venue"));
				m.setRegdate(rs.getString("regdate"));

				regList.add(m);
			}

		} catch (Exception ex) {
			System.out.println("Error is " + ex);
		}
		return regList;
	}

	

}
