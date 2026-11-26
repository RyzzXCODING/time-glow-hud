package com.alpoyy.timeglow.common;

/** Available HUD arrangement presets. */
public enum WidgetLayout {
	STANDARD("Standard"),
	COMPACT("Compact"),
	WIDE("Wide"),
	MINIMAL("Minimal");

	private final String displayName;

	WidgetLayout(String displayName) {
		this.displayName = displayName;
	}

	public String getDisplayName() {
		return displayName;
	}

	public WidgetLayout next() {
		WidgetLayout[] values = values();
		return values[(ordinal() + 1) % values.length];
	}
}
