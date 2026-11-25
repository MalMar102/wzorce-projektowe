package eu.jpereira.trainings.designpatterns.structural.composite.model;

public abstract class Shape {
	private int x;
	private int y;

	// ZMIANA: Zwraca siebie jako CompositeShape, jeśli nim jest (w przeciwnym razie null)
	public CompositeShape asComposite() {
		if (this instanceof CompositeShape) {
			return (CompositeShape) this;
		}
		return null;
	}

	// ZMIANA: Przesuwa kształt, a jeśli jest kompozytem — rekurencyjnie przesuwa też dzieci
	public void move(int xIncrement, int yIncrement) {
		this.x += xIncrement;
		this.y += yIncrement;
		if (asComposite() != null) {
			for (Shape child : asComposite().getShapes()) {
				child.move(xIncrement, yIncrement);
			}
		}
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public abstract ShapeType getType();
}
