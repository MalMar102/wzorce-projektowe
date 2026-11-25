package eu.jpereira.trainings.designpatterns.creational.abstractfactory;

import eu.jpereira.trainings.designpatterns.creational.abstractfactory.xml.XMLReportBody;
import eu.jpereira.trainings.designpatterns.creational.abstractfactory.xml.XMLReportFooter;
import eu.jpereira.trainings.designpatterns.creational.abstractfactory.xml.XMLReportHeader;

// ZMIANA: Konkretna fabryka tworząca elementy raportu XML
public class XMLReportElementsFactory implements ReportElementsFactory {

	@Override
	public ReportBody createReportBody() {
		return new XMLReportBody();
	}

	@Override
	public ReportHeader createReportHeader() {
		return new XMLReportHeader();
	}

	@Override
	public ReportFooter createReportFooter() {
		return new XMLReportFooter();
	}
}