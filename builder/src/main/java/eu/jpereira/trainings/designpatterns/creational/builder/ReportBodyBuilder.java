package eu.jpereira.trainings.designpatterns.creational.builder;

import eu.jpereira.trainings.designpatterns.creational.builder.model.ReportBody;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SaleEntry;

// ZMIANA: Wspólny interfejs dla wszystkich klas budujących raporty (Builder)
public interface ReportBodyBuilder {
	ReportBodyBuilder setSaleEntry(SaleEntry saleEntry);
	ReportBody getReportBody();
}// Zadanie 2: Builder
