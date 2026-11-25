package eu.jpereira.trainings.designpatterns.creational.builder;

import eu.jpereira.trainings.designpatterns.creational.builder.model.Report;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SaleEntry;

public class ReportAssembler {

	private SaleEntry saleEntry;

	public void setSaleEntry(SaleEntry saleEntry) {
		this.saleEntry = saleEntry;
	}

	// ZMIANA: Metoda Director przyjmująca dowolny ReportBodyBuilder
	public Report getReport(ReportBodyBuilder builder) {
		Report report = new Report();
		report.setReportBody(builder.setSaleEntry(this.saleEntry).getReportBody());
		return report;
	}

	// ZMIANA: Delegacja do odpowiednich builderów (zachowuje kompatybilność z testami)
	public Report getReport(String type) {
		if (type.equals("JSON")) {
			return getReport(new JSONReportBodyBuilder());
		} else if (type.equals("XML")) {
			return getReport(new XMLReportBodyBuilder());
		} else if (type.equals("HTML")) {
			return getReport(new HTMLReportBodyBuilder());
		}
		return new Report();
	}
}// Zadanie 2: Builder
