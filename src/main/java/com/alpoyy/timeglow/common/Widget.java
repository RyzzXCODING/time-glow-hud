package com.alpoyy.timeglow.common;

/** A normalized, screen-independent rectangle used by the HUD editor. */
public final class Widget {
	public float x;
	public float y;
	public float width;
	public float height;
	public boolean visible = true;

	public Widget(float x, float y, float width, float height) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
	}

	public boolean contains(float nx, float ny) {
		return nx >= x && nx <= x + width && ny >= y && ny <= y + height;
	}

	public boolean nearRightEdge(float nx, float tolerance) {
		return Math.abs(nx - (x + width)) <= tolerance;
	}

	public boolean nearBottomEdge(float ny, float tolerance) {
		return Math.abs(ny - (y + height)) <= tolerance;
	}
}
