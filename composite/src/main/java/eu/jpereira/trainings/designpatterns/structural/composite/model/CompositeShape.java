package eu.jpereira.trainings.designpatterns.structural.composite.model;

import java.util.ArrayList;
import java.util.List;

public abstract class CompositeShape extends Shape {

	List<Shape> shapes;

	public CompositeShape() {
		this.shapes = createShapesList();
	}

	// ZMIANA: Usuwanie kształtu z listy dzieci
	public boolean removeShape(Shape shape) {
		return this.shapes.remove(shape);
	}

	// ZMIANA: Liczba kształtów w kompozycie
	public int getShapeCount() {
		return this.shapes.size();
	}

	// ZMIANA: Dodawanie kształtu do listy dzieci
	public void addShape(Shape shape) {
		this.shapes.add(shape);
	}

	// ZMIANA: Zwracanie listy dzieci
	public List<Shape> getShapes() {
		return this.shapes;
	}

	// ZMIANA: Filtrowanie dzieci po typie (np. tylko koła)
	public List<Shape> getShapesByType(ShapeType type) {
		List<Shape> result = new ArrayList<Shape>();
		for (Shape shape : this.shapes) {
			if (shape.getType() == type) {
				result.add(shape);
			}
		}
		return result;
	}

	// ZMIANA: Zwracanie wszystkich liści (kształtów, które nie są kompozytami) w drzewie
	public List<Shape> getLeafShapes() {
		List<Shape> leafs = new ArrayList<Shape>();
		for (Shape shape : this.shapes) {
			if (shape.asComposite() == null) {
				leafs.add(shape);
			} else {
				leafs.addAll(shape.asComposite().getLeafShapes());
			}
		}
		return leafs;
	}

	// ZMIANA: Metoda wytwórcza tworząca pustą listę kształtów
	protected List<Shape> createShapesList() {
		return new ArrayList<Shape>();
	}
}