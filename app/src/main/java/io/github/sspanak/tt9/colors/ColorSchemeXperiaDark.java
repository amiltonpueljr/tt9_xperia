package io.github.sspanak.tt9.colors;

import android.content.Context;

import androidx.annotation.NonNull;

import io.github.sspanak.tt9.R;

public class ColorSchemeXperiaDark extends AbstractColorScheme {
	public static final int ID = -10;

	public ColorSchemeXperiaDark(@NonNull Context context) {
		super(context, R.style.TTheme_XperiaDark, true);
	}

	@Override
	public int getId() {
		return ID;
	}

	@Override
	public int getName() {
		return R.string.pref_color_scheme_xperia_dark;
	}
}
