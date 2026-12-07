package io.github.sspanak.tt9.ui.main.keys;

import android.content.Context;
import android.util.AttributeSet;

import io.github.sspanak.tt9.ime.modes.InputMode;

/**
 * Xperia-style "123" key: tap switches between numbers and the last text mode (T9 or abc).
 * Holding it still changes the language (inherited from LF4).
 */
public class SoftKeyXperia123 extends SoftKeyLF4 {
	private static int lastTextMode = InputMode.MODE_PREDICTIVE;

	public SoftKeyXperia123(Context context) { super(context); }
	public SoftKeyXperia123(Context context, AttributeSet attrs) { super(context, attrs); }
	public SoftKeyXperia123(Context context, AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); }

	@Override
	protected boolean handleRelease() {
		if (tt9 == null || !notSwiped()) {
			return false;
		}

		if (tt9.isInputModeNumeric()) {
			tt9.setInputMode(lastTextMode);
			if (tt9.isInputModeNumeric()) {
				// the previous text mode is not allowed in this field, fall back to cycling
				return super.handleRelease();
			}
		} else {
			lastTextMode = tt9.getInputMode().getId();
			tt9.setInputMode(InputMode.MODE_123);
			if (!tt9.isInputModeNumeric()) {
				return super.handleRelease();
			}
		}

		tt9.forceShowWindow();
		return true;
	}

	@Override
	protected String getTitle() {
		if (tt9 == null) {
			return "123";
		}
		return tt9.isInputModeNumeric() ? "abc" : "123";
	}
}
