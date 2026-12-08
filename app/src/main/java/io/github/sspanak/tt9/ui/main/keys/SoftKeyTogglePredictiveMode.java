package io.github.sspanak.tt9.ui.main.keys;

import android.content.Context;
import android.util.AttributeSet;

import io.github.sspanak.tt9.R;
import io.github.sspanak.tt9.commands.CmdTogglePredictiveMode;
import io.github.sspanak.tt9.ime.modes.InputModeKind;

/**
 * Xperia style: a pencil icon. Full pencil = predictive (T9), crossed pencil = abc (multi-tap).
 */
public class SoftKeyTogglePredictiveMode extends BaseSoftKeyWithIcons {
	private final CmdTogglePredictiveMode toggleMode = new CmdTogglePredictiveMode();

	public SoftKeyTogglePredictiveMode(Context context) { super(context); }
	public SoftKeyTogglePredictiveMode(Context context, AttributeSet attrs) { super(context, attrs); }
	public SoftKeyTogglePredictiveMode(Context context, AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); }

	@Override
	protected boolean handleRelease() {
		return toggleMode.run(tt9);
	}

	@Override
	protected String getAccessibilityText() {
		return toggleMode.getName(tt9);
	}

	@Override
	protected int getCentralIcon() {
		if (tt9 != null && !tt9.isInputModeNumeric() && !InputModeKind.isPredictive(tt9.getInputMode())) {
			return R.drawable.ic_xperia_pencil_off;
		}
		return R.drawable.ic_xperia_pencil;
	}

	@Override
	public void render() {
		resetIconCache();
		setEnabled(toggleMode.isAvailable(tt9));
		super.render();
	}
}
