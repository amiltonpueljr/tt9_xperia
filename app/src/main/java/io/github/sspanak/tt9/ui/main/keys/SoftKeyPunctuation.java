package io.github.sspanak.tt9.ui.main.keys;

import android.content.Context;
import android.util.AttributeSet;

/**
 * Xperia-style side key that types a single fixed character, taken from android:tag
 * (for example ".", "?" or "!").
 */
public class SoftKeyPunctuation extends SoftKeyText {
	public SoftKeyPunctuation(Context context) { super(context); }
	public SoftKeyPunctuation(Context context, AttributeSet attrs) { super(context, attrs); }
	public SoftKeyPunctuation(Context context, AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); }

	@Override
	protected String getKeyChar() {
		final Object tag = getTag();
		return tag != null ? tag.toString() : "";
	}

	@Override
	protected boolean shouldHide() {
		return false;
	}
}
