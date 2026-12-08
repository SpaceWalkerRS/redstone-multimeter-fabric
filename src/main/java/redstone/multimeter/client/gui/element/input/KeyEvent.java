package redstone.multimeter.client.gui.element.input;

public class KeyEvent {

	private final int keyCode;
	private final int scanCode;
	private final int modifiers;
	private final boolean repeat;

	KeyEvent(int keyCode, int scanCode, int modifiers, boolean repeat) {
		this.keyCode = keyCode;
		this.scanCode = scanCode;
		this.modifiers = modifiers;
		this.repeat = repeat;
	}

	public int keyCode() {
		return this.keyCode;
	}

	public int scanCode() {
		return this.scanCode;
	}

	public int modifiers() {
		return this.modifiers;
	}

	public boolean repeat() {
		return this.repeat;
	}

	public static KeyEvent.Press press(int keyCode, int scanCode, int modifiers, boolean repeat) {
		return new Press(keyCode, scanCode, modifiers, repeat);
	}

	public static KeyEvent.Release release(int keyCode, int scanCode, int modifiers, boolean repeat) {
		return new Release(keyCode, scanCode, modifiers, repeat);
	}

	public static class Press extends KeyEvent {

		Press(int keyCode, int scanCode, int modifiers, boolean repeat) {
			super(keyCode, scanCode, modifiers, repeat);
		}
	}

	public static class Release extends KeyEvent {

		Release(int keyCode, int scanCode, int modifiers, boolean repeat) {
			super(keyCode, scanCode, modifiers, repeat);
		}
	}
}
