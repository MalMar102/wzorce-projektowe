package eu.jpereira.trainings.designpatterns.creational.factorymethod;

import static org.junit.Assert.*;

import org.junit.Test;

public class ReportGeneratorTest extends AbstractReportingTest {

	@Test
	public void testCreateJSONReport() {
		ReportData reportData = createDummyReportData();
		ReportGenerator generator = new JSONReportGenerator(); // ZMIANA
		Report generatedReport = generator.generateReport(reportData); // ZMIANA
		assertEquals("JSON Report. Name: " + reportData.getName(), generatedReport.getReportContent());
	}

	@Test
	public void testCreateXMLReport() {
		ReportData reportData = createDummyReportData();
		ReportGenerator generator = new XMLReportGenerator(); // ZMIANA
		Report generatedReport = generator.generateReport(reportData); // ZMIANA
		assertEquals("XML Report. Name: " + reportData.getName(), generatedReport.getReportContent());
	}

	@Test
	public void testCreateHTMLReport() {
		ReportData reportData = createDummyReportData();
		ReportGenerator generator = new HTMLReportGenerator(); // ZMIANA
		Report generatedReport = generator.generateReport(reportData); // ZMIANA
		assertEquals("HTML Report. Name: " + reportData.getName(), generatedReport.getReportContent());
	}

	@Test
	public void testCreatePDFReport() {
		ReportData reportData = createDummyReportData();
		ReportGenerator generator = new PDFReportGenerator(); // ZMIANA
		Report generatedReport = generator.generateReport(reportData); // ZMIANA
		assertEquals("PDF Report. Name: " + reportData.getName(), generatedReport.getReportContent());
	}
}