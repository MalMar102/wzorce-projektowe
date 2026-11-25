package eu.jpereira.trainings.designpatterns.creational.abstractfactory;

import org.junit.Test;
import static org.junit.Assert.*;

public class ReportTest {

	@Test
	public void testCreateJSONReport() {
		Report report = new Report(new JSONReportElementsFactory()); // ZMIANA
		assertEquals("JSON", report.getBody().getType());
		assertEquals("JSON", report.getHeader().getType());
		assertEquals("JSON", report.getFooter().getType());
	}

	@Test
	public void testCreateXMLReport() {
		Report report = new Report(new XMLReportElementsFactory()); // ZMIANA
		assertEquals("XML", report.getBody().getType());
		assertEquals("XML", report.getHeader().getType());
		assertEquals("XML", report.getFooter().getType());
	}
}