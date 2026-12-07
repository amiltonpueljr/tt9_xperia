package io.github.sspanak.tt9.ui.main.keys;

import android.content.Context;
import android.util.AttributeSet;

/**
 * The "0" key, placed in the bottom row like the Xperia spacebar. Always visible: space in text
 * modes, 0 in 123 mode.
 */
public class SoftKeyXperiaSpace extends SoftKeyNumber0 {
	public SoftKeyXperiaSpace(Context context) { super(context); }
	public SoftKeyXperiaSpace(Context context, AttributeSet attrs) { super(context, attrs); }
	public SoftKeyXperiaSpace(Context context, AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); }

	@Override
	protected boolean shouldHide() {
		return false;
	}
}
