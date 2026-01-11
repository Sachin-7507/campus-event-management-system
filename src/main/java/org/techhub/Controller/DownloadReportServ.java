package org.techhub.Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import org.techhub.Model.MyRegistrationEventModel;
import org.techhub.Services.RegistrationServiceImpl;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

@WebServlet("/downloadReport")
public class DownloadReportServ extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("studentId") == null) {
			response.sendRedirect("Login.jsp");
			return;
		}

		int studentId = (int) session.getAttribute("studentId");

		RegistrationServiceImpl service = new RegistrationServiceImpl();
		List<MyRegistrationEventModel> list = service.getRegisteredEvent(studentId);

		response.setContentType("application/pdf");
		response.setHeader("Content-Disposition", "attachment; filename=My_Registered_Events.pdf");

		try {
			Document document = new Document();
			PdfWriter.getInstance(document, response.getOutputStream());
			document.open();

			// Title
			Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
			Paragraph title = new Paragraph("My Registered Events Report", titleFont);
			title.setAlignment(Element.ALIGN_CENTER);
			title.setSpacingAfter(20);
			document.add(title);

			// Table (HIDE regid & eventid)
			PdfPTable table = new PdfPTable(4);
			table.setWidthPercentage(100);
			table.setSpacingBefore(10);
			table.setWidths(new float[] { 3, 3, 3, 3 });

			addHeader(table, "Event Name");
			addHeader(table, "Event Date");
			addHeader(table, "Venue");
			addHeader(table, "Registration Date");

			for (MyRegistrationEventModel ev : list) {
				table.addCell(ev.getEventName());
				table.addCell(ev.getEventDate());
				table.addCell(ev.getVenue());
				table.addCell(ev.getRegdate());
			}

			document.add(table);
			document.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void addHeader(PdfPTable table, String text) {
		Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(text, font));
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
		table.addCell(cell);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doGet(request, response);
	}

}
