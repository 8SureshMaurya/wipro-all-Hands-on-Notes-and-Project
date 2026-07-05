package com.draw.ioc;

public class DrawShape1 {
private Shape shape;
	
	public DrawShape1(Shape shape) {
		this.shape=shape;
	}
	public void steShape(Shape shape) {
		this.shape=shape;
	}
	public void draw() {
		shape.draw();
	}

	public static void main(String[] args) {
		DrawShape1 drawShape = new DrawShape1(new Rectangle());
		drawShape.draw();
		
		drawShape.steShape(new Triangle());
		drawShape.draw();
		
		drawShape.steShape(new Paralleogram());
		drawShape.draw();
	}

}
