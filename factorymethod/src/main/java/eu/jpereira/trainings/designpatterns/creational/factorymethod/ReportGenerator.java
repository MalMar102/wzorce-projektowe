package eu.jpereira.trainings.designpatterns.creational.factorymethod;

// ZMIANA: Klasa abstrakcyjna z metodą wytwórczą (Factory Method) — zero if-ów
public abstract class ReportGenerator {

	// ZMIANA: Metoda wytwórcza implementowana przez podklasy
	protected abstract Report createReport();

	// ZMIANA: Usunięto parametr String type oraz wszystkie instrukcje if-else
	public Report generateReport(ReportData data) {
		Report generatedReport = createReport();
		if (generatedReport != null) {
			generatedReport.generateReport(data);
		}
		return generatedReport;
	}
}
