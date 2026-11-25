package eu.jpereira.trainings.designpatterns.creational.prototype.model;

import java.util.Properties;

import eu.jpereira.trainings.designpatterns.creational.prototype.VehiclePart;

public abstract class AbstractVehiclePart implements VehiclePart {
	private Properties partProperties;

	public AbstractVehiclePart(Properties properties) {
		this.partProperties = properties;
	}

	// ZMIANA: Głęboka kopia — klonujemy również obiekt Properties
	@Override
	public VehiclePart clone() throws CloneNotSupportedException {
		AbstractVehiclePart cloned = (AbstractVehiclePart) super.clone();
		if (this.partProperties != null) {
			cloned.partProperties = (Properties) this.partProperties.clone();
		}
		return cloned;
	}
}
