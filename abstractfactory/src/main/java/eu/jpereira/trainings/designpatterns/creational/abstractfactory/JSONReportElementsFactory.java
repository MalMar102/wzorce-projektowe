package eu.jpereira.trainings.designpatterns.creational.abstractfactory;

import eu.jpereira.trainings.designpatterns.creational.abstractfactory.json.JSONReportBody;
import eu.jpereira.trainings.designpatterns.creational.abstractfactory.json.JSONReportFooter;
import eu.jpereira.trainings.designpatterns.creational.abstractfactory.json.JSONReportHeader;

// ZMIANA: Konkretna fabryka tworząca elementy raportu JSON
public class JSONReportElementsFactory implements ReportElementsFactory {

	@Override
	public ReportBody createReportBody() {
		return new JSONReportBody();
	}

	@Override
	public ReportHeader createReportHeader() {
		return new JSONReportHeader();
	}

	@Override
	public ReportFooter createReportFooter() {
		return new JSONReportFooter();
	}
}