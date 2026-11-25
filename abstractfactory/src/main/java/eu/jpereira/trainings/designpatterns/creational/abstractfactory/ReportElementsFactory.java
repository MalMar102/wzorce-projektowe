package eu.jpereira.trainings.designpatterns.creational.abstractfactory;

// ZMIANA: Interfejs Fabryki Abstrakcyjnej tworzącej rodzinę elementów raportu
public interface ReportElementsFactory {
	ReportBody createReportBody();
	ReportHeader createReportHeader();
	ReportFooter createReportFooter();
}