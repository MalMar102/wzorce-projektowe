package eu.jpereira.trainings.designpatterns.creational.factorymethod;

// ZMIANA: Konkretny generator dla raportów JSON
public class JSONReportGenerator extends ReportGenerator {
	@Override
	protected Report createReport() {
		return new JSONReport();
	}
}