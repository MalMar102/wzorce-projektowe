package eu.jpereira.trainings.designpatterns.creational.factorymethod;

// ZMIANA: Konkretny generator dla raportów XML
public class XMLReportGenerator extends ReportGenerator {
	@Override
	protected Report createReport() {
		return new XMLReport();
	}
}