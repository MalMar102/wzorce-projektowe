package eu.jpereira.trainings.designpatterns.structural.decorator.channel.decorator;

import eu.jpereira.trainings.designpatterns.structural.decorator.channel.SocialChannel;

// ZMIANA: Nowy dekorator cenzurujący wskazane słowo w wiadomości
public class WordCensor extends SocialChannelDecorator {

	private String wordToCensor;

	public WordCensor(String wordToCensor) {
		this.wordToCensor = wordToCensor;
	}

	public WordCensor(String wordToCensor, SocialChannel decoratedChannel) {
		this.wordToCensor = wordToCensor;
		this.delegate = decoratedChannel;
	}

	@Override
	public void deliverMessage(String message) {
		if (message != null && wordToCensor != null) {
			message = message.replaceAll(wordToCensor, "###");
		}
		delegate.deliverMessage(message);
	}
}