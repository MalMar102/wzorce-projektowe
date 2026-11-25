package eu.jpereira.trainings.designpatterns.behavioral.strategy.appliance.communication;

public class BluetoothCommunicationStrategy implements CommunicationStrategy {

	private boolean connected = false;
	private int requestsSent = 0;

	@Override
	public void connect(ConnectionProperties properties) {
		this.connected = true;
	}

	@Override
	public void sendRequest(Request request) {
		if (connected) {
			this.requestsSent++;
		}
	}

	@Override
	public void disconnect() {
		this.connected = false;
	}

	public boolean isConnected() {
		return connected;
	}

	public int getRequestsSent() {
		return requestsSent;
	}
}