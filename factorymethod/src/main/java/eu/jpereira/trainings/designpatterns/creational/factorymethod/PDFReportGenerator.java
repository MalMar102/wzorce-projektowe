package eu.jpereira.trainings.designpatterns.creational.factorymethod;

// ZMIANA: Konkretny generator dla raportów PDF
public class PDFReportGenerator extends ReportGenerator {
	@Override
	protected Report createReport() {
		return new PDFReport();
	}
}