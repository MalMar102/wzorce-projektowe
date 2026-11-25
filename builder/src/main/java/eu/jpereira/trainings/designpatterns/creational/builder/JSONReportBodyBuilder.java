package eu.jpereira.trainings.designpatterns.creational.builder;

import java.util.Iterator;

import eu.jpereira.trainings.designpatterns.creational.builder.json.JSONReportBody;
import eu.jpereira.trainings.designpatterns.creational.builder.model.ReportBody;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SaleEntry;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SoldItem;

// ZMIANA: Osobna klasa odpowiedzialna za budowanie raportu JSON
public class JSONReportBodyBuilder implements ReportBodyBuilder {

	private SaleEntry saleEntry;

	@Override
	public ReportBodyBuilder setSaleEntry(SaleEntry saleEntry) {
		this.saleEntry = saleEntry;
		return this;
	}

	@Override
	public ReportBody getReportBody() {
		JSONReportBody reportBody = new JSONReportBody();
		reportBody.addContent("sale:{customer:{");
		reportBody.addContent("name:\"");
		reportBody.addContent(saleEntry.getCustomer().getName());
		reportBody.addContent("\",phone:\"");
		reportBody.addContent(saleEntry.getCustomer().getPhone());
		reportBody.addContent("\"}");
		reportBody.addContent(",items:[");
		Iterator<SoldItem> it = saleEntry.getSoldItems().iterator();
		while (it.hasNext()) {
			SoldItem item = it.next();
			reportBody.addContent("{name:\"");
			reportBody.addContent(item.getName());
			reportBody.addContent("\",quantity:");
			reportBody.addContent(String.valueOf(item.getQuantity()));
			reportBody.addContent(",price:");
			reportBody.addContent(String.valueOf(item.getUnitPrice()));
			reportBody.addContent("}");
			if (it.hasNext()) {
				reportBody.addContent(",");
			}
		}
		reportBody.addContent("]}");
		return reportBody;
	}
}// Zadanie 2: Builder
