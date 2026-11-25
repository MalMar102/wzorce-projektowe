package eu.jpereira.trainings.designpatterns.behavioral.state.appliance.state;

public class OffState implements ApplianceStateBehavior {

	@Override
	public ApplianceState getState() {
		return ApplianceState.OFF;
	}

	// ZMIANA: Zwraca ten sam stan (nie można uruchomić wyłączonego urządzenia)
	@Override
	public ApplianceStateBehavior start() {
		return this;
	}

	// ZMIANA: Zwraca ten sam stan
	@Override
	public ApplianceStateBehavior stop() {
		return this;
	}

	// ZMIANA: Przejście ze stanu OFF do ON
	@Override
	public ApplianceStateBehavior turnOn() {
		return ApplianceState.ON.getStateBehavior();
	}

	@Override
	public ApplianceStateBehavior turnOff() {
		return this;
	}
}
