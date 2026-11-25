package eu.jpereira.trainings.designpatterns.behavioral.state.appliance.state;

public class OnState implements ApplianceStateBehavior {

	// ZMIANA: Zwraca stan ON
	@Override
	public ApplianceState getState() {
		return ApplianceState.ON;
	}

	// ZMIANA: Przejście ze stanu ON do STARTED
	@Override
	public ApplianceStateBehavior start() {
		return ApplianceState.STARTED.getStateBehavior();
	}

	// ZMIANA: Zostaje w stanie ON (urządzenie jeszcze nie wystartowało)
	@Override
	public ApplianceStateBehavior stop() {
		return this;
	}

	// ZMIANA: Zostaje w stanie ON (już jest włączone)
	@Override
	public ApplianceStateBehavior turnOn() {
		return this;
	}

	// ZMIANA: Przejście ze stanu ON do OFF
	@Override
	public ApplianceStateBehavior turnOff() {
		return ApplianceState.OFF.getStateBehavior();
	}
}
