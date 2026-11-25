package eu.jpereira.trainings.designpatterns.creational.factorymethod;

// ZMIANA: Konkretny generator dla raportów HTML
public class HTMLReportGenerator extends ReportGenerator {
	@Override
	protected Report createReport() {
		return new HTMLReport();
	}
}