package eu.jpereira.trainings.designpatterns.creational.builder;

import java.util.Iterator;

import eu.jpereira.trainings.designpatterns.creational.builder.model.ReportBody;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SaleEntry;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SoldItem;
import eu.jpereira.trainings.designpatterns.creational.builder.xml.XMLReportBody;

// ZMIANA: Osobna klasa odpowiedzialna za budowanie raportu XML
public class XMLReportBodyBuilder implements ReportBodyBuilder {

	private SaleEntry saleEntry;

	@Override
	public ReportBodyBuilder setSaleEntry(SaleEntry saleEntry) {
		this.saleEntry = saleEntry;
		return this;
	}

	@Override
	public ReportBody getReportBody() {
		XMLReportBody reportBody = new XMLReportBody();
		reportBody.putContent("<sale><customer><name>");
		reportBody.putContent(this.saleEntry.getCustomer().getName());
		reportBody.putContent("</name><phone>");
		reportBody.putContent(this.saleEntry.getCustomer().getPhone());
		reportBody.putContent("</phone></customer>");
		reportBody.putContent("<items>");

		Iterator<SoldItem> it = saleEntry.getSoldItems().iterator();
		while (it.hasNext()) {
			SoldItem soldEntry = it.next();
			reportBody.putContent("<item><name>");
			reportBody.putContent(soldEntry.getName());
			reportBody.putContent("</name><quantity>");
			reportBody.putContent(soldEntry.getQuantity());
			reportBody.putContent("</quantity><price>");
			reportBody.putContent(soldEntry.getUnitPrice());
			reportBody.putContent("</price></item>");
		}
		reportBody.putContent("</items></sale>");
		return reportBody;
	}
}// Zadanie 2: Builder
