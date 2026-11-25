package eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty;

import eu.jpereira.trainings.designpatterns.structural.adapter.exceptions.CodeMismatchException;
import eu.jpereira.trainings.designpatterns.structural.adapter.exceptions.IncorrectDoorCodeException;
import eu.jpereira.trainings.designpatterns.structural.adapter.model.Door;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.ThirdPartyDoor.DoorState;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.CannotChangeCodeForUnlockedDoor;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.CannotChangeStateOfLockedDoor;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.CannotUnlockDoorException;

// ZMIANA: Nowa klasa implementująca wzorzec Object Adapter (kompozycja)
public class ThirdPartyDoorObjectAdapter implements Door {

	// ZMIANA: Pole przechowujące obiekt adaptowanej klasy
	private ThirdPartyDoor thirdPartyDoor = new ThirdPartyDoor();

	@Override
	public void open(String code) throws IncorrectDoorCodeException {
		// ZMIANA: Tłumaczenie open() na unlock() + setState(OPEN)
		try {
			this.thirdPartyDoor.unlock(code);
			this.thirdPartyDoor.setState(DoorState.OPEN);
		} catch (CannotUnlockDoorException e) {
			throw new IncorrectDoorCodeException();
		} catch (CannotChangeStateOfLockedDoor e) {
			throw new IncorrectDoorCodeException();
		}
	}

	@Override
	public void close() {
		// ZMIANA: Zamknięcie i ponowne zablokowanie drzwi
		try {
			this.thirdPartyDoor.setState(DoorState.CLOSED);
			this.thirdPartyDoor.lock();
		} catch (CannotChangeStateOfLockedDoor e) {
			// Drzwi są już zablokowane (zamknięte)
		}
	}

	@Override
	public boolean isOpen() {
		// ZMIANA: Sprawdzenie stanu w ThirdPartyDoor
		return this.thirdPartyDoor.getState().equals(DoorState.OPEN);
	}

	@Override
	public void changeCode(String oldCode, String newCode, String newCodeConfirmation)
			throws IncorrectDoorCodeException, CodeMismatchException {
		// ZMIANA: Walidacja potwierdzenia kodu i delegacja zmiany do ThirdPartyDoor
		if (!newCode.equals(newCodeConfirmation)) {
			throw new CodeMismatchException();
		}
		try {
			this.thirdPartyDoor.unlock(oldCode);
			this.thirdPartyDoor.setNewLockCode(newCode);
			if (!isOpen()) {
				this.thirdPartyDoor.lock();
			}
		} catch (CannotUnlockDoorException e) {
			throw new IncorrectDoorCodeException();
		} catch (CannotChangeCodeForUnlockedDoor e) {
			throw new IncorrectDoorCodeException();
		}
	}

	@Override
	public boolean testCode(String code) {
		// ZMIANA: Próba odblokowania drzwi w celu weryfikacji kodu
		try {
			this.thirdPartyDoor.unlock(code);
			if (!isOpen()) {
				this.thirdPartyDoor.lock();
			}
			return true;
		} catch (CannotUnlockDoorException e) {
			return false;
		}
	}
}// Zadanie 1: Adapter
